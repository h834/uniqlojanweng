package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class or implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19295a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19296b;

    public or(t9 t9Var, dv dvVar) {
        this.f19295a = t9Var;
        this.f19296b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.n) obj).getClass();
        return new pr(this.f19295a, this.f19296b);
    }
}
