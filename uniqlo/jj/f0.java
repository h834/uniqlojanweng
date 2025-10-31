package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class f0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18522a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18523b;

    public f0(t9 t9Var, s8 s8Var) {
        this.f18522a = t9Var;
        this.f18523b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.c) obj).getClass();
        return new g0(this.f18522a, this.f18523b);
    }
}
