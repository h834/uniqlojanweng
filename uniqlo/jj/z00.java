package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class z00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20262a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20263b;

    public z00(t9 t9Var, d60 d60Var) {
        this.f20262a = t9Var;
        this.f20263b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.g) obj).getClass();
        return new a10(this.f20262a, this.f20263b);
    }
}
