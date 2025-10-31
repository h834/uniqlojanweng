package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18786a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f18787b;

    public i70(t9 t9Var, m90 m90Var) {
        this.f18786a = t9Var;
        this.f18787b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((dp.m) obj).getClass();
        return new j70(this.f18786a, this.f18787b);
    }
}
