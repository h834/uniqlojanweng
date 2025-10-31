package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18215a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18216b;

    public bz(t9 t9Var, d60 d60Var) {
        this.f18215a = t9Var;
        this.f18216b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.w) obj).getClass();
        return new cz(this.f18215a, this.f18216b);
    }
}
