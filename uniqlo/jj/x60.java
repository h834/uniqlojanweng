package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class x60 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20137a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f20138b;

    public x60(t9 t9Var, da0 da0Var) {
        this.f20137a = t9Var;
        this.f20138b = da0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        qo.a aVar = (qo.a) obj;
        aVar.f28622v0 = this.f20138b.a();
        t9 t9Var = this.f20137a;
        aVar.f28623w0 = t9.d(t9Var);
        aVar.f28624x0 = t9Var.F.get();
        aVar.f28625y0 = t9Var.K.get();
        aVar.f28626z0 = t9Var.J.get();
        aVar.A0 = t9Var.H.get();
    }
}
