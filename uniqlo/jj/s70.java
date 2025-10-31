package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class s70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19568a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f19569b;

    public s70(t9 t9Var, da0 da0Var) {
        this.f19568a = t9Var;
        this.f19569b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.productsearch.a) obj).getClass();
        return new t70(this.f19568a, this.f19569b);
    }
}
