package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class j3 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18841a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18842b;

    public j3(t9 t9Var, s8 s8Var) {
        this.f18841a = t9Var;
        this.f18842b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.p0) obj).getClass();
        return new k3(this.f18841a, this.f18842b);
    }
}
