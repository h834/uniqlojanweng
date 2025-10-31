package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sm implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19638a;

    /* renamed from: b, reason: collision with root package name */
    public final rm f19639b;

    public sm(t9 t9Var, rm rmVar) {
        this.f19638a = t9Var;
        this.f19639b = rmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.forceupdate.a) obj).getClass();
        return new tm(this.f19638a, this.f19639b);
    }
}
