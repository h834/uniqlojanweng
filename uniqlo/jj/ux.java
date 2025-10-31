package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ux implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19968a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19969b;

    public ux(t9 t9Var, d60 d60Var) {
        this.f19968a = t9Var;
        this.f19969b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.p) obj).getClass();
        return new vx(this.f19968a, this.f19969b);
    }
}
