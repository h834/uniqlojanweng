package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gv implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18680a;

    /* renamed from: b, reason: collision with root package name */
    public final g20 f18681b;

    public gv(t9 t9Var, g20 g20Var) {
        this.f18680a = t9Var;
        this.f18681b = g20Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((yn.a) obj).getClass();
        return new hv(this.f18680a, this.f18681b);
    }
}
