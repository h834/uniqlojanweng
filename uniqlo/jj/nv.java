package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nv implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19221a;

    /* renamed from: b, reason: collision with root package name */
    public final mv f19222b;

    public nv(t9 t9Var, mv mvVar) {
        this.f19221a = t9Var;
        this.f19222b = mvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.maintenance.a) obj).getClass();
        return new ov(this.f19221a, this.f19222b);
    }
}
