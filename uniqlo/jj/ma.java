package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ma implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19073a;

    public ma(t9 t9Var, tb tbVar) {
        this.f19073a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((o9.u) obj).getClass();
        return new na(this.f19073a);
    }
}
