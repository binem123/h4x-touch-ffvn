// ffsniff — capture UDP traffic of a client phone routed through the 7 Plus.
// Usage: ffsniff [client-ip] [max-packets] [outfile]
// Run as root (needs /dev/bpf0). Logs packet heads as hex.
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <fcntl.h>
#include <errno.h>
#include <signal.h>
#include <sys/ioctl.h>
#include <sys/ioccom.h>
#include <sys/time.h>
#include <net/if.h>
#include <arpa/inet.h>

struct bpf_insn { unsigned short code; unsigned char jt; unsigned char jf; unsigned int k; };
struct bpf_program { unsigned int bf_len; struct bpf_insn *bf_insns; };
// iOS BPF uses a packed 32-bit timeval (sec,usec) header: 18 bytes before packet data
struct bpf_hdr { unsigned int bh_sec; unsigned int bh_usec; unsigned int bh_caplen; unsigned int bh_datalen; unsigned short bh_hdrlen; };
#define BPF_WORDALIGN(x) (((x) + 3) & ~3)
#define BPF_LD 0x00
#define BPF_JMP 0x05
#define BPF_RET 0x06
#define BPF_W 0x00
#define BPF_H 0x08
#define BPF_B 0x10
#define BPF_ABS 0x20
#define BPF_K 0x00
#define BPF_JEQ 0x10
#define BIOCGBLEN _IOR('B', 102, unsigned int)
#define BIOCSBLEN _IOWR('B', 102, unsigned int)
#define BIOCGDLT _IOR('B', 106, unsigned int)
#define BIOCSETF _IOW('B', 103, struct bpf_program)
#define BIOCSETIF _IOW('B', 108, struct ifreq)
#define BIOCSRTIMEOUT _IOW('B', 109, struct timeval)
#define BIOCIMMEDIATE _IOW('B', 112, unsigned int)
#define BIOCSSEESENT _IOW('B', 118, unsigned int)
#define BIOCPROMISC _IO('B', 105)

static FILE *g_out = NULL;
static int g_logged = 0;
static int g_max = 2000;

static void logline(const char *s) {
  if (g_out != NULL) { fputs(s, g_out); fputc('\n', g_out); fflush(g_out); }
}

int main(int argc, char **argv) {
  const char *ipstr = argc > 1 ? argv[1] : "192.168.1.120";
  if (argc > 2) g_max = atoi(argv[2]);
  const char *outpath = argc > 3 ? argv[3] : "/var/mobile/udp_log.txt";
  unsigned int a = 0, b = 0, c = 0, d = 0;
  int any = (strcmp(ipstr, "any") == 0);
  if (!any) {
    if (sscanf(ipstr, "%u.%u.%u.%u", &a, &b, &c, &d) != 4) { fprintf(stderr, "bad ip\n"); return 1; }
  }
  g_out = fopen(outpath, "a");
  if (g_out == NULL) { fprintf(stderr, "open %s: %s\n", outpath, strerror(errno)); return 1; }
  int fd = open("/dev/bpf0", O_RDONLY);
  if (fd < 0) { fprintf(stderr, "bpf open: %s\n", strerror(errno)); return 1; }
  struct ifreq ifr; memset(&ifr, 0, sizeof(ifr));
  strcpy(ifr.ifr_name, "en0");
  if (ioctl(fd, BIOCSETIF, &ifr) < 0) { fprintf(stderr, "setif: %s\n", strerror(errno)); return 1; }
  int one = 1;
  ioctl(fd, BIOCIMMEDIATE, &one);
  ioctl(fd, BIOCSSEESENT, &one);
  ioctl(fd, BIOCPROMISC, NULL);
  unsigned int blen = 131072;
  int rb = ioctl(fd, BIOCSBLEN, &blen);
  struct timeval tv; tv.tv_sec = 0; tv.tv_usec = 300000;
  int rt = ioctl(fd, BIOCSRTIMEOUT, &tv);
  unsigned int ipv = (a << 24) | (b << 16) | (c << 8) | d;
  struct bpf_insn filter_host[] = {
    { BPF_LD|BPF_H|BPF_ABS, 0, 0, 12 },
    { BPF_JMP|BPF_JEQ|BPF_K, 0, 6, 0x0800 },
    { BPF_LD|BPF_B|BPF_ABS, 0, 0, 23 },
    { BPF_JMP|BPF_JEQ|BPF_K, 0, 4, 17 },
    { BPF_LD|BPF_W|BPF_ABS, 0, 0, 26 },
    { BPF_JMP|BPF_JEQ|BPF_K, 3, 0, ipv },
    { BPF_LD|BPF_W|BPF_ABS, 0, 0, 30 },
    { BPF_JMP|BPF_JEQ|BPF_K, 1, 0, ipv },
    { BPF_RET|BPF_K, 0, 0, 0 },
    { BPF_RET|BPF_K, 0, 0, 0xFFFFFFFFu }
  };
  struct bpf_insn filter_any[] = {
    { BPF_LD|BPF_H|BPF_ABS, 0, 0, 12 },
    { BPF_JMP|BPF_JEQ|BPF_K, 0, 3, 0x0800 },
    { BPF_LD|BPF_B|BPF_ABS, 0, 0, 23 },
    { BPF_JMP|BPF_JEQ|BPF_K, 1, 0, 17 },
    { BPF_RET|BPF_K, 0, 0, 0 },
    { BPF_RET|BPF_K, 0, 0, 0xFFFFFFFFu }
  };
  struct bpf_program bp;
  if (any) { bp.bf_len = 6; bp.bf_insns = filter_any; }
  else { bp.bf_len = 10; bp.bf_insns = filter_host; }
  if (ioctl(fd, BIOCSETF, &bp) < 0) { fprintf(stderr, "setf: %s\n", strerror(errno)); return 1; }
  char hdr[160];
  unsigned int dlt = 0xffffffff;
  ioctl(fd, BIOCGDLT, &dlt);
  snprintf(hdr, sizeof(hdr), "# ffsniff start %s max=%d blen=%u rb=%d rt=%d dlt=%u", ipstr, g_max, blen, rb, rt, dlt);
  logline(hdr);
  unsigned int buflen = 0;
  if (ioctl(fd, BIOCGBLEN, &buflen) < 0 || buflen == 0) buflen = 65536;
  char *buf = (char *)malloc(buflen);
  if (buf == NULL) return 1;
  int dbgn = 0;
  while (g_logged < g_max) {
    ssize_t n = read(fd, buf, buflen);
    if (n < 0) {
      if (dbgn < 5) { char eb[96]; snprintf(eb, sizeof(eb), "# read err %s", strerror(errno)); logline(eb); dbgn++; }
      usleep(10000);
      continue;
    }
    if (n == 0) {
      if (dbgn < 3) { logline("# read timeout"); dbgn++; }
      continue;
    }
    if (dbgn < 3) {
      char gb[64]; snprintf(gb, sizeof(gb), "# got n=%d", (int)n); logline(gb);
      char hex[300]; int hp = snprintf(hex, sizeof(hex), "# raw ");
      for (int k = 0; k < 80 && k < (int)n; k++) hp += snprintf(hex + hp, (size_t)((int)sizeof(hex) - hp), "%02x", (unsigned char)buf[k]);
      logline(hex);
      dbgn++;
    }
    char *p = buf;
    while (p < buf + n) {
      struct bpf_hdr *bh = (struct bpf_hdr *)p;
      if (bh->bh_caplen > 0) {
        const unsigned char *pkt = (const unsigned char *)p + bh->bh_hdrlen;
        if ((int)bh->bh_caplen >= 42) {
          unsigned short eth = (unsigned short)((pkt[12] << 8) | pkt[13]);
          if (eth == 0x0800) {
            const unsigned char *ip = pkt + 14;
            int ihl = (ip[0] & 0x0F) * 4;
            if (ip[9] == 17 && ihl >= 20) {
              const unsigned char *udp = ip + ihl;
              if ((int)(udp - pkt + 8) <= (int)bh->bh_caplen) {
                unsigned short sp = (unsigned short)((udp[0] << 8) | udp[1]);
                unsigned short dp = (unsigned short)((udp[2] << 8) | udp[3]);
                unsigned short ul = (unsigned short)((udp[4] << 8) | udp[5]);
                int plen = (int)ul - 8;
                int avail = (int)bh->bh_caplen - (int)(udp - pkt) - 8;
                if (plen > avail) plen = avail;
                if (plen < 0) plen = 0;
                char line[600];
                int pos = snprintf(line, sizeof(line), "UDP %d.%d.%d.%d:%d > %d.%d.%d.%d:%d len=%d | ",
                  ip[12], ip[13], ip[14], ip[15], (int)sp, ip[16], ip[17], ip[18], ip[19], (int)dp, (int)ul);
                int hx = plen < 64 ? plen : 64;
                const unsigned char *pl = udp + 8;
                for (int k = 0; k < hx && pos < (int)sizeof(line) - 3; k++)
                  pos += snprintf(line + pos, (size_t)((int)sizeof(line) - pos), "%02x", pl[k]);
                logline(line);
                g_logged++;
                if (g_logged >= g_max) break;
              }
            }
          }
        }
      }
      p += BPF_WORDALIGN(bh->bh_hdrlen + bh->bh_caplen);
    }
  }
  free(buf);
  close(fd);
  logline("# ffsniff done");
  fclose(g_out);
  return 0;
}
