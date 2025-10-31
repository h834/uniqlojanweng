package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class l4 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18978a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18979b;

    public l4(t9 t9Var, s8 s8Var) {
        this.f18978a = t9Var;
        this.f18979b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.g) obj).getClass();
        return new m4(this.f18978a, this.f18979b);
    }
}
