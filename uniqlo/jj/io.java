package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class io implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18817a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18818b;

    public io(t9 t9Var, dv dvVar) {
        this.f18817a = t9Var;
        this.f18818b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((on.d) obj).getClass();
        return new jo(this.f18817a, this.f18818b);
    }
}
