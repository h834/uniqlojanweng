package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vz implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20048a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20049b;

    public vz(t9 t9Var, d60 d60Var) {
        this.f20048a = t9Var;
        this.f20049b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.d0) obj).getClass();
        return new wz(this.f20048a, this.f20049b);
    }
}
