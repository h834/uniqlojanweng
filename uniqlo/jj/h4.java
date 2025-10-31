package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class h4 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18703a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18704b;

    public h4(t9 t9Var, s8 s8Var) {
        this.f18703a = t9Var;
        this.f18704b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.m) obj).getClass();
        return new i4(this.f18703a, this.f18704b);
    }
}
