package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class o80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19260a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f19261b;

    public o80(t9 t9Var, da0 da0Var) {
        this.f19260a = t9Var;
        this.f19261b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new p80(this.f19260a, this.f19261b);
    }
}
