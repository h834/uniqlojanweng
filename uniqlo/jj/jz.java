package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18897a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18898b;

    public jz(t9 t9Var, d60 d60Var) {
        this.f18897a = t9Var;
        this.f18898b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.a) obj).getClass();
        return new kz(this.f18897a, this.f18898b);
    }
}
