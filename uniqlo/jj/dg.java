package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dg implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18379a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18380b;

    public dg(t9 t9Var, mm mmVar) {
        this.f18379a = t9Var;
        this.f18380b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.a) obj).getClass();
        return new eg(this.f18379a, this.f18380b);
    }
}
