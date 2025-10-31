package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ar implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18134a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18135b;

    public ar(t9 t9Var, dv dvVar) {
        this.f18134a = t9Var;
        this.f18135b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((po.p) obj).getClass();
        return new br(this.f18134a, this.f18135b);
    }
}
