package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class t70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19682a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f19683b;

    public t70(t9 t9Var, da0 da0Var) {
        this.f19682a = t9Var;
        this.f19683b = da0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        com.uniqlo.ja.catalogue.view.mobile.productsearch.a aVar = (com.uniqlo.ja.catalogue.view.mobile.productsearch.a) obj;
        aVar.f34826f0 = this.f19683b.a();
        t9 t9Var = this.f19682a;
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
        t9Var.K.get();
        aVar.f11037t0 = new an.r();
    }
}
