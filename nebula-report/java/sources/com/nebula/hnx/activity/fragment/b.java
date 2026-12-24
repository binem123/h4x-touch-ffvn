package com.nebula.hnx.activity.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.nebula.hnx.activity.fragment.b;
import com.nebula.hnx.adb.activation.AdbPairingService;
import com.nebula.hnx.adb.activation.AdbStarter;
import com.nebula.hnx.adb.activation.core.NebulaPreferences;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import com.nebula.hnx.client.widget.GlassFrameLayout;
import defpackage.be1;
import defpackage.c90;
import defpackage.cg0;
import defpackage.cw1;
import defpackage.d4;
import defpackage.g4;
import defpackage.h4;
import defpackage.i4;
import defpackage.j4;
import defpackage.k;
import defpackage.mn0;
import defpackage.q4;
import defpackage.r4;
import defpackage.wu;
import defpackage.y3;
import defpackage.zg;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class b extends zg {
    public static final /* synthetic */ int f0 = 0;
    public r4 U;
    public h4 V;
    public Runnable W;
    public Dialog X;
    public LinearLayout Y;
    public View Z;
    public final Handler a0 = new Handler(Looper.getMainLooper());
    public final ExecutorService b0 = Executors.newSingleThreadExecutor();
    public final g4 c0 = new g4(0, this);
    public final y3 d0 = new y3(this);
    public final j4 e0 = new j4(this);

    @Override // defpackage.n70
    public final void E(View view, Bundle bundle) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.btn_pair);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.btn_start);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.btn_guide);
        ImageView imageView = (ImageView) view.findViewById(R.id.button_back);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.btn_start_shizuku);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.btn_start_root);
        this.Y = (LinearLayout) view.findViewById(R.id.card_adb_limited);
        this.Z = view.findViewById(R.id.btn_start_tcp);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(R.id.til_tcp_port);
        final int i = 0;
        view.findViewById(R.id.btn_toggle_tcp_port).setOnClickListener(new d4(i, textInputLayout));
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(R.id.edit_tcp_port);
        textInputEditText.setText(String.valueOf(NebulaPreferences.getTcpPort()));
        textInputEditText.addTextChangedListener(new i4(this, textInputLayout));
        final int i2 = 6;
        this.Z.setOnClickListener(new View.OnClickListener(this) { // from class: c4
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                int i4 = 0;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        bVar.O(true);
                        return;
                    case 1:
                        AtomicBoolean atomicBoolean = de1.a;
                        if (be1.g() && be1.c() == 0) {
                            bVar.N(true);
                            de1.a(bVar.J());
                            return;
                        }
                        if (!be1.g()) {
                            Toast.makeText(bVar.J(), R.string.shizuku_not_ready, 1).show();
                            return;
                        }
                        if (be1.g() && be1.c() != 0) {
                            try {
                                bg0 bg0Var = be1.b;
                                if (bg0Var == null) {
                                    throw new IllegalStateException("binder haven't been received");
                                }
                                zf0 zf0Var = (zf0) bg0Var;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                                    parcelObtain.writeInt(9001);
                                    zf0Var.a.transact(15, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            } catch (RemoteException e) {
                                cw1.l(e);
                                return;
                            }
                        }
                        return;
                    case 2:
                        String[] strArr = u71.a;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= 7) {
                                String str = System.getenv("PATH");
                                if (str != null) {
                                    String[] strArrSplit = str.split(":");
                                    int length = strArrSplit.length;
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 < length) {
                                            if (!new File(strArrSplit[i6], "su").exists()) {
                                                i6++;
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(bVar.J(), R.string.root_not_available, 1).show();
                                return;
                            }
                            if (!new File(strArr[i5]).exists()) {
                                i5++;
                            }
                        }
                        Context contextJ = bVar.J();
                        a4 a4Var = new a4(bVar);
                        if (u71.b.compareAndSet(false, true)) {
                            new Thread(new f71(2, eu.n(contextJ), a4Var), "RootStarter").start();
                            bVar.N(true);
                            bVar.a0.postDelayed(new b4(bVar, i4), 20000L);
                            return;
                        }
                        return;
                    case 3:
                        bVar.O(false);
                        return;
                    case 4:
                        on2.K(bVar.I(), "https://www.youtube.com/watch?v=fSML-FKWhhg&t=2s");
                        return;
                    case 5:
                        bVar.M().n();
                        return;
                    default:
                        bVar.N(true);
                        AdbStarter.startAdbTcp(bVar.J(), new a4(bVar));
                        return;
                }
            }
        });
        cg0.E(view, (GlassFrameLayout) view.findViewById(R.id.headerActivation), view.findViewById(R.id.headerActivationContent), view.findViewById(R.id.activationScroll), null, (GlassFrameLayout) view.findViewById(R.id.backGlass));
        boolean zCheckAdbPermissionLimited = NebulaUserService.checkAdbPermissionLimited();
        LinearLayout linearLayout6 = this.Y;
        if (zCheckAdbPermissionLimited) {
            linearLayout6.setVisibility(0);
        } else {
            linearLayout6.setVisibility(8);
        }
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: c4
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i;
                int i4 = 0;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        bVar.O(true);
                        return;
                    case 1:
                        AtomicBoolean atomicBoolean = de1.a;
                        if (be1.g() && be1.c() == 0) {
                            bVar.N(true);
                            de1.a(bVar.J());
                            return;
                        }
                        if (!be1.g()) {
                            Toast.makeText(bVar.J(), R.string.shizuku_not_ready, 1).show();
                            return;
                        }
                        if (be1.g() && be1.c() != 0) {
                            try {
                                bg0 bg0Var = be1.b;
                                if (bg0Var == null) {
                                    throw new IllegalStateException("binder haven't been received");
                                }
                                zf0 zf0Var = (zf0) bg0Var;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                                    parcelObtain.writeInt(9001);
                                    zf0Var.a.transact(15, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            } catch (RemoteException e) {
                                cw1.l(e);
                                return;
                            }
                        }
                        return;
                    case 2:
                        String[] strArr = u71.a;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= 7) {
                                String str = System.getenv("PATH");
                                if (str != null) {
                                    String[] strArrSplit = str.split(":");
                                    int length = strArrSplit.length;
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 < length) {
                                            if (!new File(strArrSplit[i6], "su").exists()) {
                                                i6++;
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(bVar.J(), R.string.root_not_available, 1).show();
                                return;
                            }
                            if (!new File(strArr[i5]).exists()) {
                                i5++;
                            }
                        }
                        Context contextJ = bVar.J();
                        a4 a4Var = new a4(bVar);
                        if (u71.b.compareAndSet(false, true)) {
                            new Thread(new f71(2, eu.n(contextJ), a4Var), "RootStarter").start();
                            bVar.N(true);
                            bVar.a0.postDelayed(new b4(bVar, i4), 20000L);
                            return;
                        }
                        return;
                    case 3:
                        bVar.O(false);
                        return;
                    case 4:
                        on2.K(bVar.I(), "https://www.youtube.com/watch?v=fSML-FKWhhg&t=2s");
                        return;
                    case 5:
                        bVar.M().n();
                        return;
                    default:
                        bVar.N(true);
                        AdbStarter.startAdbTcp(bVar.J(), new a4(bVar));
                        return;
                }
            }
        });
        final int i3 = 1;
        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: c4
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                int i5 = 0;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        bVar.O(true);
                        return;
                    case 1:
                        AtomicBoolean atomicBoolean = de1.a;
                        if (be1.g() && be1.c() == 0) {
                            bVar.N(true);
                            de1.a(bVar.J());
                            return;
                        }
                        if (!be1.g()) {
                            Toast.makeText(bVar.J(), R.string.shizuku_not_ready, 1).show();
                            return;
                        }
                        if (be1.g() && be1.c() != 0) {
                            try {
                                bg0 bg0Var = be1.b;
                                if (bg0Var == null) {
                                    throw new IllegalStateException("binder haven't been received");
                                }
                                zf0 zf0Var = (zf0) bg0Var;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                                    parcelObtain.writeInt(9001);
                                    zf0Var.a.transact(15, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            } catch (RemoteException e) {
                                cw1.l(e);
                                return;
                            }
                        }
                        return;
                    case 2:
                        String[] strArr = u71.a;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= 7) {
                                String str = System.getenv("PATH");
                                if (str != null) {
                                    String[] strArrSplit = str.split(":");
                                    int length = strArrSplit.length;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < length) {
                                            if (!new File(strArrSplit[i7], "su").exists()) {
                                                i7++;
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(bVar.J(), R.string.root_not_available, 1).show();
                                return;
                            }
                            if (!new File(strArr[i6]).exists()) {
                                i6++;
                            }
                        }
                        Context contextJ = bVar.J();
                        a4 a4Var = new a4(bVar);
                        if (u71.b.compareAndSet(false, true)) {
                            new Thread(new f71(2, eu.n(contextJ), a4Var), "RootStarter").start();
                            bVar.N(true);
                            bVar.a0.postDelayed(new b4(bVar, i5), 20000L);
                            return;
                        }
                        return;
                    case 3:
                        bVar.O(false);
                        return;
                    case 4:
                        on2.K(bVar.I(), "https://www.youtube.com/watch?v=fSML-FKWhhg&t=2s");
                        return;
                    case 5:
                        bVar.M().n();
                        return;
                    default:
                        bVar.N(true);
                        AdbStarter.startAdbTcp(bVar.J(), new a4(bVar));
                        return;
                }
            }
        });
        final int i4 = 2;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: c4
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i4;
                int i6 = 0;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        bVar.O(true);
                        return;
                    case 1:
                        AtomicBoolean atomicBoolean = de1.a;
                        if (be1.g() && be1.c() == 0) {
                            bVar.N(true);
                            de1.a(bVar.J());
                            return;
                        }
                        if (!be1.g()) {
                            Toast.makeText(bVar.J(), R.string.shizuku_not_ready, 1).show();
                            return;
                        }
                        if (be1.g() && be1.c() != 0) {
                            try {
                                bg0 bg0Var = be1.b;
                                if (bg0Var == null) {
                                    throw new IllegalStateException("binder haven't been received");
                                }
                                zf0 zf0Var = (zf0) bg0Var;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                                    parcelObtain.writeInt(9001);
                                    zf0Var.a.transact(15, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            } catch (RemoteException e) {
                                cw1.l(e);
                                return;
                            }
                        }
                        return;
                    case 2:
                        String[] strArr = u71.a;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= 7) {
                                String str = System.getenv("PATH");
                                if (str != null) {
                                    String[] strArrSplit = str.split(":");
                                    int length = strArrSplit.length;
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < length) {
                                            if (!new File(strArrSplit[i8], "su").exists()) {
                                                i8++;
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(bVar.J(), R.string.root_not_available, 1).show();
                                return;
                            }
                            if (!new File(strArr[i7]).exists()) {
                                i7++;
                            }
                        }
                        Context contextJ = bVar.J();
                        a4 a4Var = new a4(bVar);
                        if (u71.b.compareAndSet(false, true)) {
                            new Thread(new f71(2, eu.n(contextJ), a4Var), "RootStarter").start();
                            bVar.N(true);
                            bVar.a0.postDelayed(new b4(bVar, i6), 20000L);
                            return;
                        }
                        return;
                    case 3:
                        bVar.O(false);
                        return;
                    case 4:
                        on2.K(bVar.I(), "https://www.youtube.com/watch?v=fSML-FKWhhg&t=2s");
                        return;
                    case 5:
                        bVar.M().n();
                        return;
                    default:
                        bVar.N(true);
                        AdbStarter.startAdbTcp(bVar.J(), new a4(bVar));
                        return;
                }
            }
        });
        final int i5 = 3;
        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: c4
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i5;
                int i7 = 0;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        bVar.O(true);
                        return;
                    case 1:
                        AtomicBoolean atomicBoolean = de1.a;
                        if (be1.g() && be1.c() == 0) {
                            bVar.N(true);
                            de1.a(bVar.J());
                            return;
                        }
                        if (!be1.g()) {
                            Toast.makeText(bVar.J(), R.string.shizuku_not_ready, 1).show();
                            return;
                        }
                        if (be1.g() && be1.c() != 0) {
                            try {
                                bg0 bg0Var = be1.b;
                                if (bg0Var == null) {
                                    throw new IllegalStateException("binder haven't been received");
                                }
                                zf0 zf0Var = (zf0) bg0Var;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                                    parcelObtain.writeInt(9001);
                                    zf0Var.a.transact(15, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            } catch (RemoteException e) {
                                cw1.l(e);
                                return;
                            }
                        }
                        return;
                    case 2:
                        String[] strArr = u71.a;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= 7) {
                                String str = System.getenv("PATH");
                                if (str != null) {
                                    String[] strArrSplit = str.split(":");
                                    int length = strArrSplit.length;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < length) {
                                            if (!new File(strArrSplit[i9], "su").exists()) {
                                                i9++;
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(bVar.J(), R.string.root_not_available, 1).show();
                                return;
                            }
                            if (!new File(strArr[i8]).exists()) {
                                i8++;
                            }
                        }
                        Context contextJ = bVar.J();
                        a4 a4Var = new a4(bVar);
                        if (u71.b.compareAndSet(false, true)) {
                            new Thread(new f71(2, eu.n(contextJ), a4Var), "RootStarter").start();
                            bVar.N(true);
                            bVar.a0.postDelayed(new b4(bVar, i7), 20000L);
                            return;
                        }
                        return;
                    case 3:
                        bVar.O(false);
                        return;
                    case 4:
                        on2.K(bVar.I(), "https://www.youtube.com/watch?v=fSML-FKWhhg&t=2s");
                        return;
                    case 5:
                        bVar.M().n();
                        return;
                    default:
                        bVar.N(true);
                        AdbStarter.startAdbTcp(bVar.J(), new a4(bVar));
                        return;
                }
            }
        });
        final int i6 = 4;
        linearLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: c4
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i6;
                int i8 = 0;
                b bVar = this.b;
                switch (i7) {
                    case 0:
                        bVar.O(true);
                        return;
                    case 1:
                        AtomicBoolean atomicBoolean = de1.a;
                        if (be1.g() && be1.c() == 0) {
                            bVar.N(true);
                            de1.a(bVar.J());
                            return;
                        }
                        if (!be1.g()) {
                            Toast.makeText(bVar.J(), R.string.shizuku_not_ready, 1).show();
                            return;
                        }
                        if (be1.g() && be1.c() != 0) {
                            try {
                                bg0 bg0Var = be1.b;
                                if (bg0Var == null) {
                                    throw new IllegalStateException("binder haven't been received");
                                }
                                zf0 zf0Var = (zf0) bg0Var;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                                    parcelObtain.writeInt(9001);
                                    zf0Var.a.transact(15, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            } catch (RemoteException e) {
                                cw1.l(e);
                                return;
                            }
                        }
                        return;
                    case 2:
                        String[] strArr = u71.a;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= 7) {
                                String str = System.getenv("PATH");
                                if (str != null) {
                                    String[] strArrSplit = str.split(":");
                                    int length = strArrSplit.length;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < length) {
                                            if (!new File(strArrSplit[i10], "su").exists()) {
                                                i10++;
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(bVar.J(), R.string.root_not_available, 1).show();
                                return;
                            }
                            if (!new File(strArr[i9]).exists()) {
                                i9++;
                            }
                        }
                        Context contextJ = bVar.J();
                        a4 a4Var = new a4(bVar);
                        if (u71.b.compareAndSet(false, true)) {
                            new Thread(new f71(2, eu.n(contextJ), a4Var), "RootStarter").start();
                            bVar.N(true);
                            bVar.a0.postDelayed(new b4(bVar, i8), 20000L);
                            return;
                        }
                        return;
                    case 3:
                        bVar.O(false);
                        return;
                    case 4:
                        on2.K(bVar.I(), "https://www.youtube.com/watch?v=fSML-FKWhhg&t=2s");
                        return;
                    case 5:
                        bVar.M().n();
                        return;
                    default:
                        bVar.N(true);
                        AdbStarter.startAdbTcp(bVar.J(), new a4(bVar));
                        return;
                }
            }
        });
        final int i7 = 5;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c4
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i8 = i7;
                int i9 = 0;
                b bVar = this.b;
                switch (i8) {
                    case 0:
                        bVar.O(true);
                        return;
                    case 1:
                        AtomicBoolean atomicBoolean = de1.a;
                        if (be1.g() && be1.c() == 0) {
                            bVar.N(true);
                            de1.a(bVar.J());
                            return;
                        }
                        if (!be1.g()) {
                            Toast.makeText(bVar.J(), R.string.shizuku_not_ready, 1).show();
                            return;
                        }
                        if (be1.g() && be1.c() != 0) {
                            try {
                                bg0 bg0Var = be1.b;
                                if (bg0Var == null) {
                                    throw new IllegalStateException("binder haven't been received");
                                }
                                zf0 zf0Var = (zf0) bg0Var;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                                    parcelObtain.writeInt(9001);
                                    zf0Var.a.transact(15, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            } catch (RemoteException e) {
                                cw1.l(e);
                                return;
                            }
                        }
                        return;
                    case 2:
                        String[] strArr = u71.a;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= 7) {
                                String str = System.getenv("PATH");
                                if (str != null) {
                                    String[] strArrSplit = str.split(":");
                                    int length = strArrSplit.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length) {
                                            if (!new File(strArrSplit[i11], "su").exists()) {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(bVar.J(), R.string.root_not_available, 1).show();
                                return;
                            }
                            if (!new File(strArr[i10]).exists()) {
                                i10++;
                            }
                        }
                        Context contextJ = bVar.J();
                        a4 a4Var = new a4(bVar);
                        if (u71.b.compareAndSet(false, true)) {
                            new Thread(new f71(2, eu.n(contextJ), a4Var), "RootStarter").start();
                            bVar.N(true);
                            bVar.a0.postDelayed(new b4(bVar, i9), 20000L);
                            return;
                        }
                        return;
                    case 3:
                        bVar.O(false);
                        return;
                    case 4:
                        on2.K(bVar.I(), "https://www.youtube.com/watch?v=fSML-FKWhhg&t=2s");
                        return;
                    case 5:
                        bVar.M().n();
                        return;
                    default:
                        bVar.N(true);
                        AdbStarter.startAdbTcp(bVar.J(), new a4(bVar));
                        return;
                }
            }
        });
        c90 c90Var = this.N;
        if (c90Var == null) {
            cw1.t("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
        } else {
            c90Var.f();
            c90Var.c.a(new wu() { // from class: com.nebula.hnx.activity.fragment.ActivationFragment$3
                @Override // defpackage.wu
                public final void a(mn0 mn0Var) {
                    b bVar = this.a;
                    bVar.a0.removeCallbacks(bVar.c0);
                }

                @Override // defpackage.wu
                public final void b(mn0 mn0Var) {
                    b bVar = this.a;
                    bVar.a0.post(bVar.c0);
                }

                @Override // defpackage.wu
                public final void c(mn0 mn0Var) {
                    b bVar = this.a;
                    NebulaUserService.removeConnectionBinderListener(bVar.V);
                    bVar.a0.removeCallbacksAndMessages(null);
                    Runnable runnable = bVar.W;
                    if (runnable != null) {
                        runnable.run();
                        bVar.W = null;
                    }
                    Dialog dialog = bVar.X;
                    if (dialog != null) {
                        dialog.dismiss();
                        bVar.X = null;
                    }
                    AdbPairingService.Companion companion = AdbPairingService.Companion;
                    if (companion.getActivationCallback() == bVar.e0) {
                        companion.setActivationCallback(null);
                    }
                    bVar.Y = null;
                    bVar.Z = null;
                }

                @Override // defpackage.wu
                public final void f(mn0 mn0Var) {
                    NebulaUserService.addConnectionBinderListener(this.a.V);
                }
            });
        }
    }

    public final void N(boolean z) {
        Dialog dialog = this.X;
        if (!z) {
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            this.X.dismiss();
            return;
        }
        if (dialog == null) {
            View viewInflate = LayoutInflater.from(J()).inflate(R.layout.dialog_loading, (ViewGroup) null);
            Dialog dialog2 = new Dialog(J());
            this.X = dialog2;
            dialog2.requestWindowFeature(1);
            this.X.setContentView(viewInflate);
            this.X.setCancelable(false);
            Window window = this.X.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setLayout(-2, -2);
            }
        }
        if (this.X.isShowing()) {
            return;
        }
        this.X.show();
    }

    public final void O(final boolean z) {
        if (AdbStarter.isActivating()) {
            Toast.makeText(J(), R.string.adb_activation_running, 0).show();
        } else {
            N(true);
            this.W = AdbStarter.startAdbWireless(J(), new AdbStarter.Callback() { // from class: z3
                @Override // com.nebula.hnx.adb.activation.AdbStarter.Callback
                public final void onResult(boolean z2, String str) {
                    b bVar = this.a;
                    bVar.W = null;
                    if (z2 || !bVar.n()) {
                        return;
                    }
                    bVar.N(false);
                    if (!z) {
                        Toast.makeText(bVar.J(), str, 1).show();
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS");
                        intent.putExtra(":settings:fragment_args_key", "toggle_adb_wireless");
                        intent.addFlags(1350598656);
                        bVar.U.a(intent, null);
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.SETTINGS");
                        intent2.addFlags(268435456);
                        bVar.U.a(intent2, null);
                    }
                    AdbPairingService.Companion companion = AdbPairingService.Companion;
                    companion.setActivationCallback(bVar.e0);
                    bVar.J().startService(companion.startIntent(bVar.J()));
                }
            });
        }
    }

    @Override // defpackage.n70
    public final void t(Bundle bundle) {
        super.t(bundle);
        this.V = new h4(this);
        be1.i.add(this.d0);
        this.U = H(new k(1), new q4(4));
    }

    @Override // defpackage.n70
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.fragment_activation, viewGroup, false);
    }

    @Override // defpackage.n70
    public final void v() {
        this.C = true;
        NebulaUserService.removeConnectionBinderListener(this.V);
        be1.i.remove(this.d0);
    }
}
