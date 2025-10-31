package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class c70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18238a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18239b;

    public c70(t9 t9Var, da0 da0Var) {
        this.f18238a = t9Var;
        this.f18239b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.c) obj).getClass();
        return new d70(this.f18238a, this.f18239b);
    }
}
