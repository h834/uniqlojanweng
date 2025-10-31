package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class j implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18830a;

    public j(t9 t9Var, s8 s8Var) {
        this.f18830a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.a) obj).getClass();
        return new k(this.f18830a);
    }
}
