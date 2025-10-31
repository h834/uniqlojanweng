package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class d5 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18302a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18303b;

    public d5(t9 t9Var, s8 s8Var) {
        this.f18302a = t9Var;
        this.f18303b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.v) obj).getClass();
        return new e5(this.f18302a, this.f18303b);
    }
}
