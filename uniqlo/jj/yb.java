package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yb implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20216a;

    public yb(t9 t9Var, gb gbVar) {
        this.f20216a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((p9.v0) obj).getClass();
        return new zb(this.f20216a);
    }
}
