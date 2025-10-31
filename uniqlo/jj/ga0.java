package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ga0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18631a;

    /* renamed from: b, reason: collision with root package name */
    public final ma0 f18632b;

    public ga0(t9 t9Var, ma0 ma0Var) {
        this.f18631a = t9Var;
        this.f18632b = ma0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new ha0(this.f18631a, this.f18632b);
    }
}
