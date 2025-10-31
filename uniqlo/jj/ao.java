package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ao implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18130a;

    public ao(t9 t9Var, dv dvVar) {
        this.f18130a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.cart.a) obj).getClass();
        return new bo(this.f18130a);
    }
}
