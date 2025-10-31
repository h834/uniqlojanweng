package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class y1 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20189a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20190b;

    public y1(t9 t9Var, s8 s8Var) {
        this.f20189a = t9Var;
        this.f20190b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.l) obj).getClass();
        return new z1(this.f20189a, this.f20190b);
    }
}
