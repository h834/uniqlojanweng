package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class h5 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18706a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18707b;

    public h5(t9 t9Var, s8 s8Var) {
        this.f18706a = t9Var;
        this.f18707b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qj.a) obj).getClass();
        return new i5(this.f18706a, this.f18707b);
    }
}
