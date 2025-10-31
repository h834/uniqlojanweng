package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class h0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18691a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18692b;

    public h0(t9 t9Var, s8 s8Var) {
        this.f18691a = t9Var;
        this.f18692b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.d) obj).getClass();
        return new i0(this.f18691a, this.f18692b);
    }
}
