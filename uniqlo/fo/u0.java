package fo;

import android.widget.ImageView;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class u0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14354a;

    public u0(ImageView imageView, t0 t0Var) {
        this.f14354a = t0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vt.a.f33658a.f("supportStartPostponedEnterTransition", new Object[0]);
        t0 t0Var = this.f14354a;
        t0Var.f0().supportStartPostponedEnterTransition();
        t0Var.T0.f1812b.getValue();
    }
}
