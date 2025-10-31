package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class td0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19867a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f19868b;

    public td0(t9 t9Var, qd0 qd0Var) {
        this.f19867a = t9Var;
        this.f19868b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((yo.j) obj).getClass();
        return new ud0(this.f19867a, this.f19868b);
    }
}
