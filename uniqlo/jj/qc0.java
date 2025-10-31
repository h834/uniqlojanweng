package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qc0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19419a;

    /* renamed from: b, reason: collision with root package name */
    public final pc0 f19420b;

    public qc0(t9 t9Var, pc0 pc0Var) {
        this.f19419a = t9Var;
        this.f19420b = pc0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.startupconsent.a) obj).getClass();
        return new rc0(this.f19419a, this.f19420b);
    }
}
