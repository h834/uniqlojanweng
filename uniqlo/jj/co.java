package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class co implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18269a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18270b;

    public co(t9 t9Var, dv dvVar) {
        this.f18269a = t9Var;
        this.f18270b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.a) obj).getClass();
        return new Cdo(this.f18269a, this.f18270b);
    }
}
