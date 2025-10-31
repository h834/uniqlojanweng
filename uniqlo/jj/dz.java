package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18447a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18448b;

    public dz(t9 t9Var, d60 d60Var) {
        this.f18447a = t9Var;
        this.f18448b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.g) obj).getClass();
        return new ez(this.f18447a, this.f18448b);
    }
}
