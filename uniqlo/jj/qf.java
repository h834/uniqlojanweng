package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qf implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19441a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19442b;

    public qf(t9 t9Var, mm mmVar) {
        this.f19441a = t9Var;
        this.f19442b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.w) obj).getClass();
        return new rf(this.f19441a, this.f19442b);
    }
}
