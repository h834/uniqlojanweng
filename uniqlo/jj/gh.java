package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gh implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18660a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18661b;

    public gh(t9 t9Var, mm mmVar) {
        this.f18660a = t9Var;
        this.f18661b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((po.p) obj).getClass();
        return new hh(this.f18660a, this.f18661b);
    }
}
