package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ry implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19545a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19546b;

    public ry(t9 t9Var, d60 d60Var) {
        this.f19545a = t9Var;
        this.f19546b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bo.a) obj).getClass();
        return new sy(this.f19545a, this.f19546b);
    }
}
