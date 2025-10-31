package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zo implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20313a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20314b;

    public zo(t9 t9Var, dv dvVar) {
        this.f20313a = t9Var;
        this.f20314b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.j) obj).getClass();
        return new ap(this.f20313a, this.f20314b);
    }
}
