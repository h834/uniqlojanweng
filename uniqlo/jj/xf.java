package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xf implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20159a;

    public xf(t9 t9Var, mm mmVar) {
        this.f20159a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((s9.d0) obj).getClass();
        return new yf(this.f20159a);
    }
}
