package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class lc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18996a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18997b;

    public lc(t9 t9Var, mm mmVar) {
        this.f18996a = t9Var;
        this.f18997b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((hn.e) obj).getClass();
        return new mc(this.f18996a, this.f18997b);
    }
}
