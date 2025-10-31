package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19163a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19164b;

    public n0(t9 t9Var, s8 s8Var) {
        this.f19163a = t9Var;
        this.f19164b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.b) obj).getClass();
        return new o0(this.f19163a, this.f19164b);
    }
}
