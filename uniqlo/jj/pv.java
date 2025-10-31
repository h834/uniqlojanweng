package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class pv implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19377a;

    /* renamed from: b, reason: collision with root package name */
    public final g20 f19378b;

    public pv(t9 t9Var, g20 g20Var) {
        this.f19377a = t9Var;
        this.f19378b = g20Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new qv(this.f19377a, this.f19378b);
    }
}
