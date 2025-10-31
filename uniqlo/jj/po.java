package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class po implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19367a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19368b;

    public po(t9 t9Var, dv dvVar) {
        this.f19367a = t9Var;
        this.f19368b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((sn.j) obj).getClass();
        return new qo(this.f19367a, this.f19368b);
    }
}
