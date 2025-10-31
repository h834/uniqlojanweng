package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class u1 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19909a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19910b;

    public u1(t9 t9Var, s8 s8Var) {
        this.f19909a = t9Var;
        this.f19910b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.j) obj).getClass();
        return new v1(this.f19909a, this.f19910b);
    }
}
