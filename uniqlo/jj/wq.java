package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20106a;

    public wq(t9 t9Var, dv dvVar) {
        this.f20106a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.c) obj).getClass();
        return new xq(this.f20106a);
    }
}
