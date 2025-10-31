package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19406a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19407b;

    public q70(t9 t9Var, m90 m90Var) {
        this.f19406a = t9Var;
        this.f19407b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.w) obj).getClass();
        return new r70(this.f19406a, this.f19407b);
    }
}
