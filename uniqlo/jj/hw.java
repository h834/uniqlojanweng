package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18757a;

    public hw(t9 t9Var, d60 d60Var) {
        this.f18757a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.a) obj).getClass();
        return new iw(this.f18757a);
    }
}
