package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18213a;

    public bw(t9 t9Var, d60 d60Var) {
        this.f18213a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.b) obj).getClass();
        return new cw(this.f18213a);
    }
}
