package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ye implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20225a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20226b;

    public ye(t9 t9Var, mm mmVar) {
        this.f20225a = t9Var;
        this.f20226b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((dp.m) obj).getClass();
        return new ze(this.f20225a, this.f20226b);
    }
}
