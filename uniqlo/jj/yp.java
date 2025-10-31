package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yp implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20243a;

    public yp(t9 t9Var, dv dvVar) {
        this.f20243a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((s9.c0) obj).getClass();
        return new zp(this.f20243a);
    }
}
