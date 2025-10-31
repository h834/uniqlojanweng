package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class o70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19257a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f19258b;

    public o70(t9 t9Var, da0 da0Var) {
        this.f19257a = t9Var;
        this.f19258b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.w) obj).getClass();
        return new p70(this.f19257a, this.f19258b);
    }
}
