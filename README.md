# H4X Touch FF VN

Ứng dụng Android gốc của H4X: **trợ lý chơi game Free Fire VN — tăng nhạy màn**, không root, không quảng cáo, không theo dõi.

- App: `H4X Touch FF VN` · package `com.h4x.touch` · v1.0.0
- Game đích: **Free Fire VN**
  - Primary Android package: `com.garena.ffvn` (Free Fire VN mới)
  - Legacy fallback: `com.dts.freefirevn` (Free Fire VN cũ)
- APK: `H4X_Touch_FFVN_v1.0.0.apk`
- Ngôn ngữ UI: Tiếng Việt
- Yêu cầu: Android 8.0+ (`minSdk 26`)

## Tính năng

- **Tăng nhạy màn FF VN**: tốc độ con trỏ `-7..+7`, preset FF VN, áp dụng/đọc lại để xác nhận.
- **Sensitivity Area / Kiểm tra cảm ứng**: canvas đa điểm, đo số ngón, sự kiện/giây, khoảng cách sự kiện, độ trễ dispatch, khoảng kéo và “Điểm nhạy (theo sự kiện)”.
- **HUD Free Fire VN**: bong bóng nổi kéo được, bảng HUD với FPS ước lượng, nhiệt độ pin, RAM trống, tốc độ con trỏ; nút Dừng/Đóng.
- **Hồ sơ Free Fire VN**: 6 preset FF VN, áp dụng nhanh.
- **Thông tin thiết bị**: model, Android, màn hình/refresh rate, RAM, CPU, pin, con trỏ, mạng; sao chép báo cáo.
- **Công cụ**: mở Free Fire VN, DND/Game Mode, tối ưu pin, mở nhanh cài đặt, lệnh ADB có thể sao chép.
- **Boost nhạy FF VN**: một chạm đặt con trỏ `+4`, bật HUD nếu có quyền Overlay, mở tối ưu pin.
- **Chế độ thi đấu (1 chạm)**: boost nhạy, DND (nếu có quyền), giữ màn hình sáng 30 phút, bật HUD — tắt sẽ khôi phục cài đặt gốc.
- **Ô H4X Boost trên thanh thông báo**: Quick Settings Tile bật/tắt chế độ thi đấu không cần mở app.
- **HUD nâng cấp**: pin % + nhiệt độ, RAM trống, tốc độ con trỏ, FPS ước lượng.
- **AutoClick Macro**: spam keo FF VN — đặt vị trí nút Keo/Gloo Wall, giữ nút AUTO để bấm liên tục (hoặc chạy bật/tắt), vẫn kéo tâm bằng ngón khác; nhịp/thời gian chạm 0.001–100 ms (AccessibilityService, không root).

## Android ảo trên GitHub Actions

Workflow [`.github/workflows/android.yml`](.github/workflows/android.yml) sẽ:

1. Build APK release bằng Gradle.
2. Bật Android emulator ảo (API 34, `pixel_6`, `x86_64`).
3. Cài APK, mở `MainActivity`, bật `HudService`, kiểm tra logcat và chụp screenshot.
4. Upload artifact `H4X_Touch_FFVN_v1.0.0` và ảnh `h4x-touch-screenshots`.
5. Tạo bản Release để tải APK trực tiếp.

### Cách lấy APK

1. Vào tab **Actions**: https://github.com/binem123/h4x-touch-ffvn/actions
2. Mở run **Build APK and test on Android emulator** mới nhất.
3. Tải artifact **H4X_Touch_FFVN_v1.0.0**, hoặc vào **Releases** và tải `H4X_Touch_FFVN_v1.0.0.apk`.
4. Cài APK lên điện thoại Android (cho phép “Cài đặt ứng dụng không rõ nguồn gốc”), mở app và test.
5. **Xem trực tiếp**: mở **Releases** → bản `v1.0.0-build.<số>` → tải `h4x_touch_home.png` (màn hình chính) và `h4x_touch_hud.png` (HUD nổi) do Android ảo chụp, không cần đăng nhập GitHub.
6. Không có stream máy ảo theo thời gian thực — workflow chỉ chụp 2 ảnh trên trong lúc smoke test (artifact **h4x-touch-screenshots** vẫn được upload nếu cần).

## Quyền

- `SYSTEM_ALERT_WINDOW`: HUD nổi.
- `WRITE_SETTINGS`: đổi `Settings.System.POINTER_SPEED` / `touch_sensitivity`.
- `POST_NOTIFICATIONS`, `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_SPECIAL_USE`: HUD foreground service.
- `ACCESS_NOTIFICATION_POLICY`: DND/Game Mode.
- `ACCESS_NETWORK_STATE`: hiển thị loại mạng.
- `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`: xin bỏ tối ưu pin.

Không có `INTERNET`, không ads, không analytics, không `QUERY_ALL_PACKAGES`; chỉ khai báo `<queries>` cho `com.garena.ffvn` và `com.dts.freefirevn`.

## Giới hạn thực tế

- Không root nên app không thể tăng touch-sampling phần cứng, đọc kernel input hay vượt input curve của game. Các tính năng là preset, đo cảm ứng, HUD, phím tắt cài đặt, lệnh ADB/Shizuku/OEM.
- FPS HUD là **ước lượng nhịp vẽ của lớp phủ**, không phải FPS thực trong game.
- App là tiện ích gốc của H4X, không liên kết với Nebula Touch/Henpeex Project.

## Build local

```sh
gradle assembleRelease
```

APK ra ở `app/build/outputs/apk/release/app-release.apk` (release ký bằng debug key), sau đó đổi tên thành `H4X_Touch_FFVN_v1.0.0.apk`.
