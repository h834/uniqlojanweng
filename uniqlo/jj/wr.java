package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wr implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20107a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20108b;

    public wr(t9 t9Var, dv dvVar) {
        this.f20107a = t9Var;
        this.f20108b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.v) obj).getClass();
        return new xr(this.f20107a, this.f20108b);
    }
}
