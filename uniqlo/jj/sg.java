package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sg implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19630a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19631b;

    public sg(t9 t9Var, mm mmVar) {
        this.f19630a = t9Var;
        this.f19631b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.p0) obj).getClass();
        return new tg(this.f19630a, this.f19631b);
    }
}
