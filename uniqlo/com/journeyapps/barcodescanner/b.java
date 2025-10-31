package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.Log;
import com.journeyapps.barcodescanner.a;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import n1.g;
import sh.m;
import vi.c;
import xh.e;
import xh.i;

/* compiled from: CaptureManager.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f10548n = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Activity f10549a;

    /* renamed from: b, reason: collision with root package name */
    public final DecoratedBarcodeView f10550b;
    public final i h;

    /* renamed from: i, reason: collision with root package name */
    public final e f10556i;

    /* renamed from: j, reason: collision with root package name */
    public final Handler f10557j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10560m;

    /* renamed from: c, reason: collision with root package name */
    public int f10551c = -1;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10552d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10553e = true;

    /* renamed from: f, reason: collision with root package name */
    public String f10554f = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f10555g = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10558k = false;

    /* renamed from: l, reason: collision with root package name */
    public final a f10559l = new a();

    public b(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        C0133b c0133b = new C0133b();
        this.f10560m = false;
        this.f10549a = activity;
        this.f10550b = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().f10536r.add(c0133b);
        this.f10557j = new Handler();
        this.h = new i(activity, new g(this, 19));
        this.f10556i = new e(activity);
    }

    public final void a() {
        boolean z10;
        DecoratedBarcodeView decoratedBarcodeView = this.f10550b;
        c cVar = decoratedBarcodeView.getBarcodeView().f10527a;
        if (cVar != null && !cVar.f33458g) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.f10549a.finish();
        } else {
            this.f10558k = true;
        }
        decoratedBarcodeView.f10509a.c();
        this.h.a();
    }

    public final void b(String str) {
        Activity activity = this.f10549a;
        if (!activity.isFinishing() && !this.f10555g && !this.f10558k) {
            if (str.isEmpty()) {
                str = activity.getString(R.string.zxing_msg_camera_framework_bug);
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle(activity.getString(R.string.zxing_app_name));
            builder.setMessage(str);
            builder.setPositiveButton(R.string.zxing_button_ok, new ui.e(this, 0));
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ui.f
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    com.journeyapps.barcodescanner.b.this.f10549a.finish();
                }
            });
            builder.show();
        }
    }

    /* compiled from: CaptureManager.java */
    /* renamed from: com.journeyapps.barcodescanner.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0133b implements a.e {
        public C0133b() {
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void b(Exception exc) {
            b bVar = b.this;
            bVar.b(bVar.f10549a.getString(R.string.zxing_msg_camera_framework_bug));
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void d() {
            b bVar = b.this;
            if (bVar.f10558k) {
                int i10 = b.f10548n;
                Log.d("b", "Camera closed; finishing activity");
                bVar.f10549a.finish();
            }
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void a() {
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void c() {
        }

        @Override // com.journeyapps.barcodescanner.a.e
        public final void e() {
        }
    }

    /* compiled from: CaptureManager.java */
    /* loaded from: classes2.dex */
    public class a implements ui.a {
        public a() {
        }

        @Override // ui.a
        public final void b(ui.c cVar) {
            b.this.f10550b.f10509a.c();
            e eVar = b.this.f10556i;
            synchronized (eVar) {
                if (eVar.f35732b) {
                    eVar.a();
                }
            }
            b.this.f10557j.post(new l0.g(15, this, cVar));
        }

        @Override // ui.a
        public final void a(List<m> list) {
        }
    }
}
