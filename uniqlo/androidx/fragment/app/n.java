package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.lifecycle.w;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogFragment.java */
/* loaded from: classes.dex */
public class n extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: f0, reason: collision with root package name */
    public Handler f3495f0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f3503o0;

    /* renamed from: q0, reason: collision with root package name */
    public Dialog f3505q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f3506r0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f3507s0;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f3508t0;
    public final a g0 = new a();

    /* renamed from: h0, reason: collision with root package name */
    public final b f3496h0 = new b();

    /* renamed from: i0, reason: collision with root package name */
    public final c f3497i0 = new c();

    /* renamed from: j0, reason: collision with root package name */
    public int f3498j0 = 0;

    /* renamed from: k0, reason: collision with root package name */
    public int f3499k0 = 0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f3500l0 = true;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f3501m0 = true;

    /* renamed from: n0, reason: collision with root package name */
    public int f3502n0 = -1;

    /* renamed from: p0, reason: collision with root package name */
    public final d f3504p0 = new d();

    /* renamed from: u0, reason: collision with root package name */
    public boolean f3509u0 = false;

    /* compiled from: DialogFragment.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar = n.this;
            nVar.f3497i0.onDismiss(nVar.f3505q0);
        }
    }

    /* compiled from: DialogFragment.java */
    /* loaded from: classes.dex */
    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            n nVar = n.this;
            Dialog dialog = nVar.f3505q0;
            if (dialog != null) {
                nVar.onCancel(dialog);
            }
        }
    }

    /* compiled from: DialogFragment.java */
    /* loaded from: classes.dex */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            n nVar = n.this;
            Dialog dialog = nVar.f3505q0;
            if (dialog != null) {
                nVar.onDismiss(dialog);
            }
        }
    }

    /* compiled from: DialogFragment.java */
    /* loaded from: classes.dex */
    public class d implements androidx.lifecycle.y<androidx.lifecycle.r> {
        public d() {
        }

        @Override // androidx.lifecycle.y
        public final void b(androidx.lifecycle.r rVar) {
            if (rVar != null) {
                n nVar = n.this;
                if (nVar.f3501m0) {
                    View i02 = nVar.i0();
                    if (i02.getParent() == null) {
                        if (nVar.f3505q0 != null) {
                            if (h0.H(3)) {
                                Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + nVar.f3505q0);
                            }
                            nVar.f3505q0.setContentView(i02);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
            }
        }
    }

    /* compiled from: DialogFragment.java */
    /* loaded from: classes.dex */
    public class e extends x {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f3514a;

        public e(Fragment.b bVar) {
            this.f3514a = bVar;
        }

        @Override // androidx.fragment.app.x
        public final View e(int i10) {
            x xVar = this.f3514a;
            if (xVar.f()) {
                return xVar.e(i10);
            }
            Dialog dialog = n.this.f3505q0;
            if (dialog != null) {
                return dialog.findViewById(i10);
            }
            return null;
        }

        @Override // androidx.fragment.app.x
        public final boolean f() {
            if (!this.f3514a.f() && !n.this.f3509u0) {
                return false;
            }
            return true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated
    public final void H() {
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void J(@NonNull Context context) {
        super.J(context);
        androidx.lifecycle.x<androidx.lifecycle.r> xVar = this.Y;
        xVar.getClass();
        androidx.lifecycle.w.a("observeForever");
        d dVar = this.f3504p0;
        w.b bVar = new w.b(xVar, dVar);
        androidx.lifecycle.w<androidx.lifecycle.r>.d h = xVar.f3777b.h(dVar, bVar);
        if (!(h instanceof w.c)) {
            if (h == null) {
                bVar.a(true);
            }
            if (!this.f3508t0) {
                this.f3507s0 = false;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    @Override // androidx.fragment.app.Fragment
    public void K(Bundle bundle) {
        boolean z10;
        super.K(bundle);
        this.f3495f0 = new Handler();
        if (this.F == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f3501m0 = z10;
        if (bundle != null) {
            this.f3498j0 = bundle.getInt("android:style", 0);
            this.f3499k0 = bundle.getInt("android:theme", 0);
            this.f3500l0 = bundle.getBoolean("android:cancelable", true);
            this.f3501m0 = bundle.getBoolean("android:showsDialog", this.f3501m0);
            this.f3502n0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O() {
        this.M = true;
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            this.f3506r0 = true;
            dialog.setOnDismissListener(null);
            this.f3505q0.dismiss();
            if (!this.f3507s0) {
                onDismiss(this.f3505q0);
            }
            this.f3505q0 = null;
            this.f3509u0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void P() {
        this.M = true;
        if (!this.f3508t0 && !this.f3507s0) {
            this.f3507s0 = true;
        }
        this.Y.g(this.f3504p0);
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public final LayoutInflater Q(Bundle bundle) {
        LayoutInflater Q = super.Q(bundle);
        boolean z10 = this.f3501m0;
        if (z10 && !this.f3503o0) {
            if (z10 && !this.f3509u0) {
                try {
                    this.f3503o0 = true;
                    Dialog v02 = v0(bundle);
                    this.f3505q0 = v02;
                    if (this.f3501m0) {
                        y0(v02, this.f3498j0);
                        Context u = u();
                        if (u instanceof Activity) {
                            this.f3505q0.setOwnerActivity((Activity) u);
                        }
                        this.f3505q0.setCancelable(this.f3500l0);
                        this.f3505q0.setOnCancelListener(this.f3496h0);
                        this.f3505q0.setOnDismissListener(this.f3497i0);
                        this.f3509u0 = true;
                    } else {
                        this.f3505q0 = null;
                    }
                } finally {
                    this.f3503o0 = false;
                }
            }
            if (h0.H(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f3505q0;
            if (dialog != null) {
                return Q.cloneInContext(dialog.getContext());
            }
            return Q;
        }
        if (h0.H(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f3501m0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
            } else {
                Log.d("FragmentManager", "mCreatingDialog = true: " + str);
            }
        }
        return Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void W(@NonNull Bundle bundle) {
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i10 = this.f3498j0;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.f3499k0;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z10 = this.f3500l0;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f3501m0;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i12 = this.f3502n0;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void X() {
        this.M = true;
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            this.f3506r0 = false;
            dialog.show();
            View decorView = this.f3505q0.getWindow().getDecorView();
            androidx.lifecycle.v0.a(decorView, this);
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            q4.f.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Y() {
        this.M = true;
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void a0(Bundle bundle) {
        Bundle bundle2;
        this.M = true;
        if (this.f3505q0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f3505q0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void c0(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.c0(layoutInflater, viewGroup, bundle);
        if (this.O == null && this.f3505q0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f3505q0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        if (!this.f3506r0) {
            if (h0.H(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            u0(true, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public final x p() {
        return new e(new Fragment.b());
    }

    public void s0() {
        u0(false, false);
    }

    public final void t0() {
        u0(true, false);
    }

    public final void u0(boolean z10, boolean z11) {
        if (this.f3507s0) {
            return;
        }
        this.f3507s0 = true;
        this.f3508t0 = false;
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f3505q0.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.f3495f0.getLooper()) {
                    onDismiss(this.f3505q0);
                } else {
                    this.f3495f0.post(this.g0);
                }
            }
        }
        this.f3506r0 = true;
        if (this.f3502n0 >= 0) {
            h0 w10 = w();
            int i10 = this.f3502n0;
            if (i10 >= 0) {
                w10.s(new h0.q(i10, 1), z10);
                this.f3502n0 = -1;
                return;
            }
            throw new IllegalArgumentException(ag.x.f("Bad id: ", i10));
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(w());
        aVar.f3569p = true;
        aVar.n(this);
        if (z10) {
            aVar.h();
        } else {
            aVar.g();
        }
    }

    @NonNull
    public Dialog v0(Bundle bundle) {
        if (h0.H(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new androidx.activity.m(g0(), this.f3499k0);
    }

    @NonNull
    public final Dialog w0() {
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public final void x0(int i10, int i11) {
        if (h0.H(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i10 + ", " + i11);
        }
        this.f3498j0 = i10;
        if (i10 == 2 || i10 == 3) {
            this.f3499k0 = android.R.style.Theme.Panel;
        }
        if (i11 != 0) {
            this.f3499k0 = i11;
        }
    }

    public void y0(@NonNull Dialog dialog, int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
            } else {
                return;
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void z0(@NonNull h0 h0Var, String str) {
        this.f3507s0 = false;
        this.f3508t0 = true;
        androidx.fragment.app.a e10 = a0.a.e(h0Var, h0Var);
        e10.f3569p = true;
        e10.d(0, this, str, 1);
        e10.g();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface dialogInterface) {
    }
}
