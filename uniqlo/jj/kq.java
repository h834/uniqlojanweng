package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18951a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18952b;

    public kq(t9 t9Var, dv dvVar) {
        this.f18951a = t9Var;
        this.f18952b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.d0) obj).getClass();
        return new lq(this.f18951a, this.f18952b);
    }
}
