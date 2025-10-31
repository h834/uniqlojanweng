package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bc0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18183a;

    /* renamed from: b, reason: collision with root package name */
    public final pc0 f18184b;

    public bc0(t9 t9Var, pc0 pc0Var) {
        this.f18183a = t9Var;
        this.f18184b = pc0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new cc0(this.f18183a, this.f18184b);
    }
}
