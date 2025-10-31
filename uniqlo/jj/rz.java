package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19547a;

    public rz(t9 t9Var, d60 d60Var) {
        this.f19547a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.x2) obj).getClass();
        return new sz(this.f19547a);
    }
}
