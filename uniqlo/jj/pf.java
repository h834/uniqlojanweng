package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class pf implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19354a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19355b;

    public pf(t9 t9Var, mm mmVar) {
        this.f19354a = t9Var;
        this.f19355b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.j jVar = (ko.j) obj;
        jVar.f21593f0 = this.f19355b.a();
        t9 t9Var = this.f19354a;
        jVar.g0 = t9.d(t9Var);
        jVar.f21596h0 = t9Var.I.get();
        jVar.f21597i0 = t9Var.J.get();
        jVar.f21598j0 = new an.r();
        jVar.f21599k0 = t9Var.F.get();
        jVar.f21601m0 = t9Var.S.get();
        jVar.f21602n0 = t9Var.H.get();
        jVar.f21603o0 = t9Var.f19823u5.get();
        jVar.f21604p0 = t9Var.K.get();
    }
}
