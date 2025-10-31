package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tp implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19887a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19888b;

    public tp(t9 t9Var, dv dvVar) {
        this.f19887a = t9Var;
        this.f19888b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.w) obj).getClass();
        return new up(this.f19887a, this.f19888b);
    }
}
