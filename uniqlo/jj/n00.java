package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19165a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19166b;

    public n00(t9 t9Var, d60 d60Var) {
        this.f19165a = t9Var;
        this.f19166b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xo.c) obj).getClass();
        return new o00(this.f19165a, this.f19166b);
    }
}
