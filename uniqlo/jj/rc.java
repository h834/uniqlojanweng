package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19505a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19506b;

    public rc(t9 t9Var, mm mmVar) {
        this.f19505a = t9Var;
        this.f19506b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.a) obj).getClass();
        return new sc(this.f19505a, this.f19506b);
    }
}
