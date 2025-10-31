package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xo implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20170a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20171b;

    public xo(t9 t9Var, dv dvVar) {
        this.f20170a = t9Var;
        this.f20171b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.c) obj).getClass();
        return new yo(this.f20170a, this.f20171b);
    }
}
