package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jr implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18886a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18887b;

    public jr(t9 t9Var, dv dvVar) {
        this.f18886a = t9Var;
        this.f18887b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        vo.a aVar = (vo.a) obj;
        aVar.f34826f0 = this.f18887b.a();
        t9 t9Var = this.f18886a;
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
        t9Var.K.get();
        aVar.f33607z0 = t9Var.N0.get();
    }
}
