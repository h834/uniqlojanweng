package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19308a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19309b;

    public p(t9 t9Var, s8 s8Var) {
        this.f19308a = t9Var;
        this.f19309b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.a) obj).getClass();
        return new q(this.f19308a, this.f19309b);
    }
}
