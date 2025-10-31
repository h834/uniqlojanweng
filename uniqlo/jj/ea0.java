package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ea0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18476a;

    /* renamed from: b, reason: collision with root package name */
    public final ma0 f18477b;

    public ea0(t9 t9Var, ma0 ma0Var) {
        this.f18476a = t9Var;
        this.f18477b = ma0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((dp.m) obj).getClass();
        return new fa0(this.f18476a, this.f18477b);
    }
}
