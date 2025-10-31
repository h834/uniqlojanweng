package r;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;

/* compiled from: FingerprintDialogFragment.java */
/* loaded from: classes.dex */
public class b0 extends androidx.fragment.app.n {
    public ImageView A0;
    public TextView B0;

    /* renamed from: v0, reason: collision with root package name */
    public final Handler f28889v0 = new Handler(Looper.getMainLooper());

    /* renamed from: w0, reason: collision with root package name */
    public final a f28890w0 = new a();

    /* renamed from: x0, reason: collision with root package name */
    public w f28891x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f28892y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f28893z0;

    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b0 b0Var = b0.this;
            Context u = b0Var.u();
            if (u == null) {
                Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
            } else {
                b0Var.f28891x0.w(1);
                b0Var.f28891x0.v(u.getString(R.string.fingerprint_dialog_touch_sensor));
            }
        }
    }

    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            b0.this.f28891x0.x(true);
        }
    }

    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    public static class c {
        public static void a(@NonNull Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* compiled from: FingerprintDialogFragment.java */
    /* loaded from: classes.dex */
    public static class d {
        public static int a() {
            return R.attr.colorError;
        }
    }

    public final int A0(int i10) {
        Context u = u();
        androidx.fragment.app.v s10 = s();
        if (u != null && s10 != null) {
            TypedValue typedValue = new TypedValue();
            u.getTheme().resolveAttribute(i10, typedValue, true);
            TypedArray obtainStyledAttributes = s10.obtainStyledAttributes(typedValue.data, new int[]{i10});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            return color;
        }
        Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
        return 0;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        androidx.fragment.app.v s10 = s();
        if (s10 != null) {
            w wVar = (w) new r0(s10).a(w.class);
            this.f28891x0 = wVar;
            if (wVar.H == null) {
                wVar.H = new androidx.lifecycle.x<>();
            }
            wVar.H.d(this, new c0(this));
            w wVar2 = this.f28891x0;
            if (wVar2.I == null) {
                wVar2.I = new androidx.lifecycle.x<>();
            }
            wVar2.I.d(this, new d0(this));
        }
        this.f28892y0 = A0(d.a());
        this.f28893z0 = A0(android.R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        this.f28889v0.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        w wVar = this.f28891x0;
        wVar.G = 0;
        wVar.w(1);
        this.f28891x0.v(y(R.string.fingerprint_dialog_touch_sensor));
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        w wVar = this.f28891x0;
        if (wVar.F == null) {
            wVar.F = new androidx.lifecycle.x<>();
        }
        w.y(wVar.F, Boolean.TRUE);
    }

    @Override // androidx.fragment.app.n
    @NonNull
    public final Dialog v0(Bundle bundle) {
        CharSequence charSequence;
        CharSequence t7;
        b.a aVar = new b.a(g0());
        t tVar = this.f28891x0.f28938f;
        CharSequence charSequence2 = null;
        if (tVar != null) {
            charSequence = tVar.f28931a;
        } else {
            charSequence = null;
        }
        aVar.setTitle(charSequence);
        View inflate = LayoutInflater.from(aVar.getContext()).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.f28891x0.getClass();
            if (TextUtils.isEmpty(null)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText((CharSequence) null);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            t tVar2 = this.f28891x0.f28938f;
            if (tVar2 != null) {
                charSequence2 = tVar2.f28932b;
            }
            if (TextUtils.isEmpty(charSequence2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence2);
            }
        }
        this.A0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.B0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (r.c.a(this.f28891x0.s())) {
            t7 = y(R.string.confirm_device_credential_password);
        } else {
            t7 = this.f28891x0.t();
        }
        b bVar = new b();
        AlertController.b bVar2 = aVar.f2134a;
        bVar2.f2117i = t7;
        bVar2.f2118j = bVar;
        aVar.setView(inflate);
        androidx.appcompat.app.b create = aVar.create();
        create.setCanceledOnTouchOutside(false);
        return create;
    }
}
