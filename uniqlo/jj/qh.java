package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qh implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19445a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19446b;

    public qh(t9 t9Var, mm mmVar) {
        this.f19445a = t9Var;
        this.f19446b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.m) obj).getClass();
        return new rh(this.f19445a, this.f19446b);
    }
}
