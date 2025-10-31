package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19227a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19228b;

    public nz(t9 t9Var, d60 d60Var) {
        this.f19227a = t9Var;
        this.f19228b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.productsearch.a) obj).getClass();
        return new oz(this.f19227a, this.f19228b);
    }
}
