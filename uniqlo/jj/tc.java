package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19863a;

    public tc(t9 t9Var, mm mmVar) {
        this.f19863a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.b) obj).getClass();
        return new uc(this.f19863a);
    }
}
