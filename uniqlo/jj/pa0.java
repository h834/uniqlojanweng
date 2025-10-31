package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class pa0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19339a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f19340b;

    public pa0(t9 t9Var, qd0 qd0Var) {
        this.f19339a = t9Var;
        this.f19340b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.a) obj).getClass();
        return new qa0(this.f19339a, this.f19340b);
    }
}
