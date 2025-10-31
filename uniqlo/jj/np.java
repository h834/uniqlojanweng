package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class np implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19213a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19214b;

    public np(t9 t9Var, dv dvVar) {
        this.f19213a = t9Var;
        this.f19214b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.t0) obj).getClass();
        return new op(this.f19213a, this.f19214b);
    }
}
