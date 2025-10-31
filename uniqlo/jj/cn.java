package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class cn implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18267a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18268b;

    public cn(t9 t9Var, dv dvVar) {
        this.f18267a = t9Var;
        this.f18268b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.a) obj).getClass();
        return new dn(this.f18267a, this.f18268b);
    }
}
