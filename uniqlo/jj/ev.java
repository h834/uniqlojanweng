package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ev implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18511a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18512b;

    public ev(t9 t9Var, dv dvVar) {
        this.f18511a = t9Var;
        this.f18512b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.f) obj).getClass();
        return new fv(this.f18511a, this.f18512b);
    }
}
