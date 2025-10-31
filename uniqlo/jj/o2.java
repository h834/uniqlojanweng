package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class o2 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19238a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19239b;

    public o2(t9 t9Var, s8 s8Var) {
        this.f19238a = t9Var;
        this.f19239b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.w) obj).getClass();
        return new p2(this.f19238a, this.f19239b);
    }
}
