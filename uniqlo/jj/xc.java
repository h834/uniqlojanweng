package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20152a;

    public xc(t9 t9Var, mm mmVar) {
        this.f20152a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.d) obj).getClass();
        return new yc(this.f20152a);
    }
}
