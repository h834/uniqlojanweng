package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18152a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18153b;

    public b00(t9 t9Var, d60 d60Var) {
        this.f18152a = t9Var;
        this.f18153b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((so.b) obj).getClass();
        return new c00(this.f18152a, this.f18153b);
    }
}
