package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18725a;

    public hc(t9 t9Var, mm mmVar) {
        this.f18725a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.a) obj).getClass();
        return new ic(this.f18725a);
    }
}
