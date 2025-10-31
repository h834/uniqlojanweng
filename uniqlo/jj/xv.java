package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xv implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20178a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20179b;

    public xv(t9 t9Var, d60 d60Var) {
        this.f20178a = t9Var;
        this.f20179b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((hn.e) obj).getClass();
        return new yv(this.f20178a, this.f20179b);
    }
}
