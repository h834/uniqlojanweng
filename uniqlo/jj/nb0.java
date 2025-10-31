package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19192a;

    public nb0(t9 t9Var, qd0 qd0Var) {
        this.f19192a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.c) obj).getClass();
        return new ob0(this.f19192a);
    }
}
