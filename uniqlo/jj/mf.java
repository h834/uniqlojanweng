package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mf implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19090a;

    public mf(t9 t9Var, mm mmVar) {
        this.f19090a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.o1) obj).getClass();
        return new nf(this.f19090a);
    }
}
