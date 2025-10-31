package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class on implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19288a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19289b;

    public on(t9 t9Var, dv dvVar) {
        this.f19288a = t9Var;
        this.f19289b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.e) obj).getClass();
        return new pn(this.f19288a, this.f19289b);
    }
}
