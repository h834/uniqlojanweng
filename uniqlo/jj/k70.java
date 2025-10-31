package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class k70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18920a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18921b;

    public k70(t9 t9Var, da0 da0Var) {
        this.f18920a = t9Var;
        this.f18921b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.j) obj).getClass();
        return new l70(this.f18920a, this.f18921b);
    }
}
