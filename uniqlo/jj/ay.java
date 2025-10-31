package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ay implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18145a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18146b;

    public ay(t9 t9Var, d60 d60Var) {
        this.f18145a = t9Var;
        this.f18146b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vn.b) obj).getClass();
        return new cy(this.f18145a, this.f18146b);
    }
}
