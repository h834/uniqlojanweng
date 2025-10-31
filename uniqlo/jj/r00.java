package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class r00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19472a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19473b;

    public r00(t9 t9Var, d60 d60Var) {
        this.f19472a = t9Var;
        this.f19473b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.h1) obj).getClass();
        return new s00(this.f19472a, this.f19473b);
    }
}
