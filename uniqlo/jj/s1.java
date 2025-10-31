package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class s1 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19552a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19553b;

    public s1(t9 t9Var, s8 s8Var) {
        this.f19552a = t9Var;
        this.f19553b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.c) obj).getClass();
        return new t1(this.f19552a, this.f19553b);
    }
}
