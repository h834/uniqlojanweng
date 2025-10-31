package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qx implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19467a;

    public qx(t9 t9Var, d60 d60Var) {
        this.f19467a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((sn.l) obj).getClass();
        return new rx(this.f19467a);
    }
}
