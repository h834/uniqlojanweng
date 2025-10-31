package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i2 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18770a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18771b;

    public i2(t9 t9Var, s8 s8Var) {
        this.f18770a = t9Var;
        this.f18771b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.v2) obj).getClass();
        return new j2(this.f18770a, this.f18771b);
    }
}
