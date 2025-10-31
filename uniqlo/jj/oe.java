package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class oe implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19275a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19276b;

    public oe(t9 t9Var, mm mmVar) {
        this.f19275a = t9Var;
        this.f19276b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.b) obj).getClass();
        return new pe(this.f19275a, this.f19276b);
    }
}
