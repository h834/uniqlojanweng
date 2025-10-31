package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yv implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20250a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20251b;

    public yv(t9 t9Var, d60 d60Var) {
        this.f20250a = t9Var;
        this.f20251b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        hn.e eVar = (hn.e) obj;
        t9 t9Var = this.f20250a;
        t9Var.H.get();
        eVar.getClass();
        eVar.f16049f0 = t9Var.K.get();
        eVar.g0 = new an.r();
        eVar.f16050h0 = t9.d(t9Var);
        eVar.f16051i0 = new fn.a(this.f20251b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        eVar.f16052j0 = t9Var.J.get();
    }
}
