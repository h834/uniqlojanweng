package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ny implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19225a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19226b;

    public ny(t9 t9Var, d60 d60Var) {
        this.f19225a = t9Var;
        this.f19226b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ao.m) obj).getClass();
        return new oy(this.f19225a, this.f19226b);
    }
}
