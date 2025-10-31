package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class t00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19665a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19666b;

    public t00(t9 t9Var, d60 d60Var) {
        this.f19665a = t9Var;
        this.f19666b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vo.a) obj).getClass();
        return new u00(this.f19665a, this.f19666b);
    }
}
