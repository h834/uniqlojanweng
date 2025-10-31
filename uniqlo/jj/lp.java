package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class lp implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19015a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19016b;

    public lp(t9 t9Var, dv dvVar) {
        this.f19015a = t9Var;
        this.f19016b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bo.a) obj).getClass();
        return new mp(this.f19015a, this.f19016b);
    }
}
