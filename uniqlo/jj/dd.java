package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18374a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18375b;

    public dd(t9 t9Var, mm mmVar) {
        this.f18374a = t9Var;
        this.f18375b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.c) obj).getClass();
        return new ed(this.f18374a, this.f18375b);
    }
}
