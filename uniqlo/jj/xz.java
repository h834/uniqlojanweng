package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20184a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20185b;

    public xz(t9 t9Var, d60 d60Var) {
        this.f20184a = t9Var;
        this.f20185b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.p0) obj).getClass();
        return new yz(this.f20184a, this.f20185b);
    }
}
