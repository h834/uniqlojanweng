package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sn implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19640a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19641b;

    public sn(t9 t9Var, dv dvVar) {
        this.f19640a = t9Var;
        this.f19641b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((kn.a) obj).getClass();
        return new tn(this.f19640a, this.f19641b);
    }
}
