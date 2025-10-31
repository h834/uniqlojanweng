package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class x10 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20124a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20125b;

    public x10(t9 t9Var, d60 d60Var) {
        this.f20124a = t9Var;
        this.f20125b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((lo.b) obj).getClass();
        return new y10(this.f20124a, this.f20125b);
    }
}
