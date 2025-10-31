package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class oq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19293a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19294b;

    public oq(t9 t9Var, dv dvVar) {
        this.f19293a = t9Var;
        this.f19294b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.f0) obj).getClass();
        return new pq(this.f19293a, this.f19294b);
    }
}
