package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bx implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18214a;

    public bx(t9 t9Var, d60 d60Var) {
        this.f18214a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.cart.a) obj).getClass();
        return new cx(this.f18214a);
    }
}
