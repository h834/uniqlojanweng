package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qn implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19453a;

    public qn(t9 t9Var, dv dvVar) {
        this.f19453a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.h) obj).getClass();
        return new rn(this.f19453a);
    }
}
