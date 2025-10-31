package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class lw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19025a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19026b;

    public lw(t9 t9Var, d60 d60Var) {
        this.f19025a = t9Var;
        this.f19026b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.e) obj).getClass();
        return new mw(this.f19025a, this.f19026b);
    }
}
