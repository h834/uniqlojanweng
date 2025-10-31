package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ei implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18494a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18495b;

    public ei(t9 t9Var, mm mmVar) {
        this.f18494a = t9Var;
        this.f18495b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.n) obj).getClass();
        return new fi(this.f18494a, this.f18495b);
    }
}
