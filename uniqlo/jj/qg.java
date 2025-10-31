package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qg implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19443a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19444b;

    public qg(t9 t9Var, mm mmVar) {
        this.f19443a = t9Var;
        this.f19444b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.d0) obj).getClass();
        return new rg(this.f19443a, this.f19444b);
    }
}
