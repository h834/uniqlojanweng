package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class of implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19277a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19278b;

    public of(t9 t9Var, mm mmVar) {
        this.f19277a = t9Var;
        this.f19278b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.j) obj).getClass();
        return new pf(this.f19277a, this.f19278b);
    }
}
