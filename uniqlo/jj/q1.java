package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q1 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19388a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19389b;

    public q1(t9 t9Var, s8 s8Var) {
        this.f19388a = t9Var;
        this.f19389b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.b) obj).getClass();
        return new r1(this.f19388a, this.f19389b);
    }
}
