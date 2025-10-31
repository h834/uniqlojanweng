package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class g70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18623a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18624b;

    public g70(t9 t9Var, da0 da0Var) {
        this.f18623a = t9Var;
        this.f18624b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((dp.m) obj).getClass();
        return new h70(this.f18623a, this.f18624b);
    }
}
