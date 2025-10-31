package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sf implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19628a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19629b;

    public sf(t9 t9Var, mm mmVar) {
        this.f19628a = t9Var;
        this.f19629b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.g) obj).getClass();
        return new tf(this.f19628a, this.f19629b);
    }
}
