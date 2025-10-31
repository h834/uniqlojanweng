package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class l3 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18975a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18976b;

    public l3(t9 t9Var, s8 s8Var) {
        this.f18975a = t9Var;
        this.f18976b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.f0) obj).getClass();
        return new m3(this.f18975a, this.f18976b);
    }
}
