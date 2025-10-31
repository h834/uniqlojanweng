package jj;

import com.uniqlo.ja.catalogue.view.mobile.startup.StartupActivity;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kc0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final StartupActivity f18932a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f18933b;

    public kc0(t9 t9Var, StartupActivity startupActivity) {
        this.f18933b = t9Var;
        this.f18932a = startupActivity;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        StartupActivity startupActivity = (StartupActivity) obj;
        t9 t9Var = this.f18933b;
        startupActivity.f11062a = t9Var.e();
        startupActivity.f11063b = new fn.a(this.f18932a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        startupActivity.f11064c = t9Var.H.get();
        startupActivity.f11066e = t9Var.N0.get();
    }
}
