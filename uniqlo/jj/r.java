package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class r implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19470a;

    public r(t9 t9Var, s8 s8Var) {
        this.f19470a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.b) obj).getClass();
        return new s(this.f19470a);
    }
}
