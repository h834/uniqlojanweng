package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class d4 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18299a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18300b;

    public d4(t9 t9Var, s8 s8Var) {
        this.f18299a = t9Var;
        this.f18300b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.h1) obj).getClass();
        return new e4(this.f18299a, this.f18300b);
    }
}
