package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class iv implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18824a;

    public iv(t9 t9Var, g20 g20Var) {
        this.f18824a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((yn.b) obj).getClass();
        return new jv(this.f18824a);
    }
}
