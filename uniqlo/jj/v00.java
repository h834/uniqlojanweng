package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class v00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19976a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19977b;

    public v00(t9 t9Var, d60 d60Var) {
        this.f19976a = t9Var;
        this.f19977b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.m) obj).getClass();
        return new w00(this.f19976a, this.f19977b);
    }
}
