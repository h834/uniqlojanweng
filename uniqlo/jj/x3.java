package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class x3 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20129a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20130b;

    public x3(t9 t9Var, s8 s8Var) {
        this.f20129a = t9Var;
        this.f20130b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((po.p) obj).getClass();
        return new y3(this.f20129a, this.f20130b);
    }
}
