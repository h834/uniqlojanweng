package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18372a;

    public dc(t9 t9Var, qd0 qd0Var) {
        this.f18372a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((wo.i) obj).getClass();
        return new ec(this.f18372a);
    }
}
