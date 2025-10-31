package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class i80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18789a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f18790b;

    public i80(t9 t9Var, m90 m90Var) {
        this.f18789a = t9Var;
        this.f18790b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.h1) obj).getClass();
        return new j80(this.f18789a, this.f18790b);
    }
}
