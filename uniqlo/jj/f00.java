package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class f00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18524a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18525b;

    public f00(t9 t9Var, d60 d60Var) {
        this.f18524a = t9Var;
        this.f18525b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.b) obj).getClass();
        return new g00(this.f18524a, this.f18525b);
    }
}
