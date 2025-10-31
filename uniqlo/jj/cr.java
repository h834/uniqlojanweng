package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class cr implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18274a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18275b;

    public cr(t9 t9Var, dv dvVar) {
        this.f18274a = t9Var;
        this.f18275b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xo.c) obj).getClass();
        return new dr(this.f18274a, this.f18275b);
    }
}
