package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20180a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20181b;

    public xw(t9 t9Var, d60 d60Var) {
        this.f20180a = t9Var;
        this.f20181b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.b) obj).getClass();
        return new yw(this.f20180a, this.f20181b);
    }
}
