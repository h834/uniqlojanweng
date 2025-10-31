package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class o1 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19235a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19236b;

    public o1(t9 t9Var, s8 s8Var) {
        this.f19235a = t9Var;
        this.f19236b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vn.b) obj).getClass();
        return new p1(this.f19235a, this.f19236b);
    }
}
