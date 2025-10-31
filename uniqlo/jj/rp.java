package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rp implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19532a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19533b;

    public rp(t9 t9Var, dv dvVar) {
        this.f19532a = t9Var;
        this.f19533b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.j) obj).getClass();
        return new sp(this.f19532a, this.f19533b);
    }
}
