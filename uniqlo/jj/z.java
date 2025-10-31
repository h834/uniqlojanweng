package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class z implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20259a;

    public z(t9 t9Var, s8 s8Var) {
        this.f20259a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.d) obj).getClass();
        return new a0(this.f20259a);
    }
}
