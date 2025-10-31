package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18862a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f18863b;

    public jb0(t9 t9Var, qd0 qd0Var) {
        this.f18862a = t9Var;
        this.f18863b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.e) obj).getClass();
        return new kb0(this.f18862a, this.f18863b);
    }
}
