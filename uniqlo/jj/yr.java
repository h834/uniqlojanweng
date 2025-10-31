package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yr implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20245a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20246b;

    public yr(t9 t9Var, dv dvVar) {
        this.f20245a = t9Var;
        this.f20246b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new zr(this.f20245a, this.f20246b);
    }
}
