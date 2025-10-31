package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19143a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19144b;

    public mq(t9 t9Var, dv dvVar) {
        this.f19143a = t9Var;
        this.f19144b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.p0) obj).getClass();
        return new nq(this.f19143a, this.f19144b);
    }
}
