package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dx implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18443a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18444b;

    public dx(t9 t9Var, d60 d60Var) {
        this.f18443a = t9Var;
        this.f18444b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.a) obj).getClass();
        return new ex(this.f18443a, this.f18444b);
    }
}
