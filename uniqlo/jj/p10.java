package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p10 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19315a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19316b;

    public p10(t9 t9Var, d60 d60Var) {
        this.f19315a = t9Var;
        this.f19316b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ap.g) obj).getClass();
        return new q10(this.f19315a, this.f19316b);
    }
}
