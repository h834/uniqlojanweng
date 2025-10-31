package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hb implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18722a;

    public hb(t9 t9Var, gb gbVar) {
        this.f18722a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((p9.n) obj).getClass();
        return new ib(this.f18722a);
    }
}
