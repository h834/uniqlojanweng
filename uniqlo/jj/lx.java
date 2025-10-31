package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class lx implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19027a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19028b;

    public lx(t9 t9Var, d60 d60Var) {
        this.f19027a = t9Var;
        this.f19028b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((on.d) obj).getClass();
        return new mx(this.f19027a, this.f19028b);
    }
}
