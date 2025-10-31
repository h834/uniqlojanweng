package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class j10 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18836a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18837b;

    public j10(t9 t9Var, d60 d60Var) {
        this.f18836a = t9Var;
        this.f18837b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.n) obj).getClass();
        return new k10(this.f18836a, this.f18837b);
    }
}
