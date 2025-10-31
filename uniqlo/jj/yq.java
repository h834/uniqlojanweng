package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20244a;

    public yq(t9 t9Var, dv dvVar) {
        this.f20244a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.d) obj).getClass();
        return new zq(this.f20244a);
    }
}
