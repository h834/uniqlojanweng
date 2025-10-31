package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20330a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20331b;

    public zz(t9 t9Var, d60 d60Var) {
        this.f20330a = t9Var;
        this.f20331b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.f0) obj).getClass();
        return new a00(this.f20330a, this.f20331b);
    }
}
