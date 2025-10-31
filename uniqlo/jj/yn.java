package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yn implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20239a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20240b;

    public yn(t9 t9Var, dv dvVar) {
        this.f20239a = t9Var;
        this.f20240b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.c) obj).getClass();
        return new zn(this.f20239a, this.f20240b);
    }
}
