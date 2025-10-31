package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hc0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18726a;

    public hc0(t9 t9Var, v60 v60Var) {
        this.f18726a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((r9.s) obj).getClass();
        return new ic0(this.f18726a);
    }
}
