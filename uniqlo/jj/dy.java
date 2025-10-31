package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dy implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18445a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18446b;

    public dy(t9 t9Var, d60 d60Var) {
        this.f18445a = t9Var;
        this.f18446b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.b) obj).getClass();
        return new ey(this.f18445a, this.f18446b);
    }
}
