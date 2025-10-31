package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19457a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19458b;

    public qq(t9 t9Var, dv dvVar) {
        this.f19457a = t9Var;
        this.f19458b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((so.b) obj).getClass();
        return new rq(this.f19457a, this.f19458b);
    }
}
