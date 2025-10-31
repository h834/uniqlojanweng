package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class as implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18136a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18137b;

    public as(t9 t9Var, dv dvVar) {
        this.f18136a = t9Var;
        this.f18137b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qj.a) obj).getClass();
        return new bs(this.f18136a, this.f18137b);
    }
}
