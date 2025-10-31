package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i1 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18767a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18768b;

    public i1(t9 t9Var, s8 s8Var) {
        this.f18767a = t9Var;
        this.f18768b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((sn.j) obj).getClass();
        return new j1(this.f18767a, this.f18768b);
    }
}
