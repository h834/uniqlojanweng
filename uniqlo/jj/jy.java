package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jy implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18895a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18896b;

    public jy(t9 t9Var, d60 d60Var) {
        this.f18895a = t9Var;
        this.f18896b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.l) obj).getClass();
        return new ky(this.f18895a, this.f18896b);
    }
}
