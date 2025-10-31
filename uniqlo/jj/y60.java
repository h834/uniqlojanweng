package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class y60 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20204a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f20205b;

    public y60(t9 t9Var, m90 m90Var) {
        this.f20204a = t9Var;
        this.f20205b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.a) obj).getClass();
        return new z60(this.f20204a, this.f20205b);
    }
}
