package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class t implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19661a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19662b;

    public t(t9 t9Var, s8 s8Var) {
        this.f19661a = t9Var;
        this.f19662b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.a) obj).getClass();
        return new u(this.f19661a, this.f19662b);
    }
}
