package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yd0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20223a;

    /* renamed from: b, reason: collision with root package name */
    public final pc0 f20224b;

    public yd0(t9 t9Var, pc0 pc0Var) {
        this.f20223a = t9Var;
        this.f20224b = pc0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.startupconsent.b) obj).getClass();
        return new zd0(this.f20223a, this.f20224b);
    }
}
