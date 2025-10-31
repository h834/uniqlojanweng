package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19646a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19647b;

    public sq(t9 t9Var, dv dvVar) {
        this.f19646a = t9Var;
        this.f19647b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.o0) obj).getClass();
        return new tq(this.f19646a, this.f19647b);
    }
}
