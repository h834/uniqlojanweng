package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mh implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19092a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19093b;

    public mh(t9 t9Var, mm mmVar) {
        this.f19092a = t9Var;
        this.f19093b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.h1) obj).getClass();
        return new nh(this.f19092a, this.f19093b);
    }
}
