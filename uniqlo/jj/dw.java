package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18441a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18442b;

    public dw(t9 t9Var, d60 d60Var) {
        this.f18441a = t9Var;
        this.f18442b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.a) obj).getClass();
        return new ew(this.f18441a, this.f18442b);
    }
}
