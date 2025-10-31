package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19861a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f19862b;

    public tb0(t9 t9Var, qd0 qd0Var) {
        this.f19861a = t9Var;
        this.f19862b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((yo.h) obj).getClass();
        return new ub0(this.f19861a, this.f19862b);
    }
}
