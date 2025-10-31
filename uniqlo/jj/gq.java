package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18673a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18674b;

    public gq(t9 t9Var, dv dvVar) {
        this.f18673a = t9Var;
        this.f18674b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.productsearch.a) obj).getClass();
        return new hq(this.f18673a, this.f18674b);
    }
}
