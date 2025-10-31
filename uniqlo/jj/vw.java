package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20043a;

    public vw(t9 t9Var, d60 d60Var) {
        this.f20043a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((nn.a) obj).getClass();
        return new ww(this.f20043a);
    }
}
