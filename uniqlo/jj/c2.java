package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class c2 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18225a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18226b;

    public c2(t9 t9Var, s8 s8Var) {
        this.f18225a = t9Var;
        this.f18226b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ao.m) obj).getClass();
        return new d2(this.f18225a, this.f18226b);
    }
}
