package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class pw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19379a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19380b;

    public pw(t9 t9Var, d60 d60Var) {
        this.f19379a = t9Var;
        this.f19380b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.c) obj).getClass();
        return new qw(this.f19379a, this.f19380b);
    }
}
