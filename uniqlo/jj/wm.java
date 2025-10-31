package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wm implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20099a;

    public wm(t9 t9Var, dv dvVar) {
        this.f20099a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.a) obj).getClass();
        return new xm(this.f20099a);
    }
}
