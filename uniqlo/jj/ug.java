package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ug implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19943a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19944b;

    public ug(t9 t9Var, mm mmVar) {
        this.f19943a = t9Var;
        this.f19944b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.f0) obj).getClass();
        return new vg(this.f19943a, this.f19944b);
    }
}
