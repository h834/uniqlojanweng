package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rd0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19511a;

    public rd0(t9 t9Var, qd0 qd0Var) {
        this.f19511a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((zo.a) obj).getClass();
        return new sd0(this.f19511a);
    }
}
