package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ae0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18116a;

    /* renamed from: b, reason: collision with root package name */
    public final ee0 f18117b;

    public ae0(t9 t9Var, ee0 ee0Var) {
        this.f18116a = t9Var;
        this.f18117b = ee0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new be0(this.f18116a, this.f18117b);
    }
}
