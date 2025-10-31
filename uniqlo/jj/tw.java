package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tw implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19896a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19897b;

    public tw(t9 t9Var, d60 d60Var) {
        this.f19896a = t9Var;
        this.f19897b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((kn.a) obj).getClass();
        return new uw(this.f19896a, this.f19897b);
    }
}
