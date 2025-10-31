package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19161a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19162b;

    public n(t9 t9Var, s8 s8Var) {
        this.f19161a = t9Var;
        this.f19162b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((hn.e) obj).getClass();
        return new o(this.f19161a, this.f19162b);
    }
}
