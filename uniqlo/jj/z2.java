package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class z2 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20267a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20268b;

    public z2(t9 t9Var, s8 s8Var) {
        this.f20267a = t9Var;
        this.f20268b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.productsearch.a) obj).getClass();
        return new a3(this.f20267a, this.f20268b);
    }
}
