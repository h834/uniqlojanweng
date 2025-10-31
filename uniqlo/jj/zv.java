package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zv implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20322a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20323b;

    public zv(t9 t9Var, d60 d60Var) {
        this.f20322a = t9Var;
        this.f20323b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.a) obj).getClass();
        return new aw(this.f20322a, this.f20323b);
    }
}
