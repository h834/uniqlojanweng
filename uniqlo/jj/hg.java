package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hg implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18734a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18735b;

    public hg(t9 t9Var, mm mmVar) {
        this.f18734a = t9Var;
        this.f18735b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.productsearch.a) obj).getClass();
        return new ig(this.f18734a, this.f18735b);
    }
}
