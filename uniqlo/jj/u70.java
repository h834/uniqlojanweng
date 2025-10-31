package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class u70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19924a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19925b;

    public u70(t9 t9Var, m90 m90Var) {
        this.f19924a = t9Var;
        this.f19925b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.d0) obj).getClass();
        return new v70(this.f19924a, this.f19925b);
    }
}
