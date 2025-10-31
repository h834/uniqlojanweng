package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class r10 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19476a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19477b;

    public r10(t9 t9Var, d60 d60Var) {
        this.f19476a = t9Var;
        this.f19477b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.v) obj).getClass();
        return new s10(this.f19476a, this.f19477b);
    }
}
