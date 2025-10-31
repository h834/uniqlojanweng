package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19223a;

    public nw(t9 t9Var, d60 d60Var) {
        this.f19223a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.h) obj).getClass();
        return new ow(this.f19223a);
    }
}
