package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19409a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19410b;

    public q80(t9 t9Var, m90 m90Var) {
        this.f19409a = t9Var;
        this.f19410b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new r80(this.f19409a, this.f19410b);
    }
}
