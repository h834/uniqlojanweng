package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18150a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18151b;

    public b0(t9 t9Var, s8 s8Var) {
        this.f18150a = t9Var;
        this.f18151b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.e) obj).getClass();
        return new c0(this.f18150a, this.f18151b);
    }
}
