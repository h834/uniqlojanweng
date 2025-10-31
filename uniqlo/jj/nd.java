package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19196a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19197b;

    public nd(t9 t9Var, mm mmVar) {
        this.f19196a = t9Var;
        this.f19197b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.c) obj).getClass();
        return new od(this.f19196a, this.f19197b);
    }
}
