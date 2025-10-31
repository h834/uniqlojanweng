package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jx implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18893a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18894b;

    public jx(t9 t9Var, d60 d60Var) {
        this.f18893a = t9Var;
        this.f18894b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((on.a) obj).getClass();
        return new kx(this.f18893a, this.f18894b);
    }
}
