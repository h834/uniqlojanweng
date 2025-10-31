package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18723a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f18724b;

    public hb0(t9 t9Var, qd0 qd0Var) {
        this.f18723a = t9Var;
        this.f18724b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.a) obj).getClass();
        return new ib0(this.f18723a, this.f18724b);
    }
}
