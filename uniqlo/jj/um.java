package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class um implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19951a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19952b;

    public um(t9 t9Var, dv dvVar) {
        this.f19951a = t9Var;
        this.f19952b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.a) obj).getClass();
        return new vm(this.f19951a, this.f19952b);
    }
}
