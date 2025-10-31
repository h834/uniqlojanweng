package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hy implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18759a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18760b;

    public hy(t9 t9Var, d60 d60Var) {
        this.f18759a = t9Var;
        this.f18760b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.j) obj).getClass();
        return new iy(this.f18759a, this.f18760b);
    }
}
