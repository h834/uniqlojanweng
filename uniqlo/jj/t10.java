package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class t10 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19669a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19670b;

    public t10(t9 t9Var, d60 d60Var) {
        this.f19669a = t9Var;
        this.f19670b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new u10(this.f19669a, this.f19670b);
    }
}
