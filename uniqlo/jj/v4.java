package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class v4 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19987a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19988b;

    public v4(t9 t9Var, s8 s8Var) {
        this.f19987a = t9Var;
        this.f19988b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.n) obj).getClass();
        return new w4(this.f19987a, this.f19988b);
    }
}
