package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class za0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20288a;

    public za0(t9 t9Var, qd0 qd0Var) {
        this.f20288a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((tn.a) obj).getClass();
        return new ab0(this.f20288a);
    }
}
