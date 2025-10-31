package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sc implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19620a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19621b;

    public sc(t9 t9Var, mm mmVar) {
        this.f19620a = t9Var;
        this.f19621b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.a aVar = (jn.a) obj;
        aVar.f20451f0 = this.f19621b.a();
        t9 t9Var = this.f19620a;
        aVar.g0 = t9.d(t9Var);
        aVar.f20452h0 = t9Var.I.get();
        aVar.f20453i0 = t9Var.K.get();
    }
}
