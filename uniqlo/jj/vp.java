package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vp implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20033a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20034b;

    public vp(t9 t9Var, dv dvVar) {
        this.f20033a = t9Var;
        this.f20034b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.g) obj).getClass();
        return new wp(this.f20033a, this.f20034b);
    }
}
