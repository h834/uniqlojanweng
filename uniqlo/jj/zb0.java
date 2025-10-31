package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zb0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20290a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20291b;

    public zb0(t9 t9Var, qd0 qd0Var) {
        this.f20290a = t9Var;
        this.f20291b = qd0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new ac0(this.f20290a, this.f20291b);
    }
}
