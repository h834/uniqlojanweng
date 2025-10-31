package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class y70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20207a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f20208b;

    public y70(t9 t9Var, m90 m90Var) {
        this.f20207a = t9Var;
        this.f20208b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.f0) obj).getClass();
        return new z70(this.f20207a, this.f20208b);
    }
}
