package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zg implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20302a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20303b;

    public zg(t9 t9Var, mm mmVar) {
        this.f20302a = t9Var;
        this.f20303b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.o0 o0Var = (ko.o0) obj;
        o0Var.f34826f0 = this.f20303b.a();
        t9 t9Var = this.f20302a;
        o0Var.g0 = t9Var.I.get();
        o0Var.f34827h0 = t9Var.J.get();
        o0Var.f34830k0 = t9.d(t9Var);
        o0Var.f21694s0 = t9Var.K.get();
    }
}
