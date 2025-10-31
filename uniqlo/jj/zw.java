package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20324a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20325b;

    public zw(t9 t9Var, d60 d60Var) {
        this.f20324a = t9Var;
        this.f20325b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.c) obj).getClass();
        return new ax(this.f20324a, this.f20325b);
    }
}
