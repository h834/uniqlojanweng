package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18588a;

    public fw(t9 t9Var, d60 d60Var) {
        this.f18588a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.b) obj).getClass();
        return new gw(this.f18588a);
    }
}
