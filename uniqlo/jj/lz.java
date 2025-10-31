package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class lz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19031a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19032b;

    public lz(t9 t9Var, d60 d60Var) {
        this.f19031a = t9Var;
        this.f19032b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.e) obj).getClass();
        return new mz(this.f19031a, this.f19032b);
    }
}
