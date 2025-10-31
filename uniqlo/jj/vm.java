package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vm implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20028a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20029b;

    public vm(t9 t9Var, dv dvVar) {
        this.f20028a = t9Var;
        this.f20029b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.a aVar = (qo.a) obj;
        aVar.f28622v0 = this.f20029b.a();
        t9 t9Var = this.f20028a;
        aVar.f28623w0 = t9.d(t9Var);
        aVar.f28624x0 = t9Var.F.get();
        aVar.f28625y0 = t9Var.K.get();
        aVar.f28626z0 = t9Var.J.get();
        aVar.A0 = t9Var.H.get();
    }
}
