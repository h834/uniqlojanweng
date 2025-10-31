package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n90 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19188a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19189b;

    public n90(t9 t9Var, m90 m90Var) {
        this.f19188a = t9Var;
        this.f19189b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.a) obj).getClass();
        return new o90(this.f19188a, this.f19189b);
    }
}
