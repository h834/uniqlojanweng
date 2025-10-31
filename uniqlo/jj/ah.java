package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ah implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18121a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18122b;

    public ah(t9 t9Var, mm mmVar) {
        this.f18121a = t9Var;
        this.f18122b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.b) obj).getClass();
        return new bh(this.f18121a, this.f18122b);
    }
}
