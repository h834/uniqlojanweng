package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vy implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20046a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20047b;

    public vy(t9 t9Var, d60 d60Var) {
        this.f20046a = t9Var;
        this.f20047b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.v2) obj).getClass();
        return new wy(this.f20046a, this.f20047b);
    }
}
