package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fp implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18578a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18579b;

    public fp(t9 t9Var, dv dvVar) {
        this.f18578a = t9Var;
        this.f18579b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ao.m) obj).getClass();
        return new gp(this.f18578a, this.f18579b);
    }
}
