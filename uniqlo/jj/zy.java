package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zy implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20328a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20329b;

    public zy(t9 t9Var, d60 d60Var) {
        this.f20328a = t9Var;
        this.f20329b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.j) obj).getClass();
        return new az(this.f20328a, this.f20329b);
    }
}
