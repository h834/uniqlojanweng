package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class m70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19052a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19053b;

    public m70(t9 t9Var, m90 m90Var) {
        this.f19052a = t9Var;
        this.f19053b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.j) obj).getClass();
        return new n70(this.f19052a, this.f19053b);
    }
}
