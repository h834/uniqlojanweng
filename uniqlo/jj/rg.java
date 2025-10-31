package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rg implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19516a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19517b;

    public rg(t9 t9Var, mm mmVar) {
        this.f19516a = t9Var;
        this.f19517b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.d0 d0Var = (ko.d0) obj;
        d0Var.f21517f0 = this.f19517b.a();
        t9 t9Var = this.f19516a;
        d0Var.g0 = t9.d(t9Var);
        d0Var.f21518h0 = t9Var.I.get();
        d0Var.f21519i0 = new an.r();
    }
}
