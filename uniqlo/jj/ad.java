package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ad implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18111a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18112b;

    public ad(t9 t9Var, mm mmVar) {
        this.f18111a = t9Var;
        this.f18112b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.e eVar = (jn.e) obj;
        eVar.f34826f0 = this.f18112b.a();
        t9 t9Var = this.f18111a;
        eVar.g0 = t9Var.I.get();
        eVar.f34827h0 = t9Var.J.get();
        eVar.f34830k0 = t9.d(t9Var);
        eVar.f20465s0 = t9Var.K.get();
        eVar.f20466t0 = new an.r();
    }
}
