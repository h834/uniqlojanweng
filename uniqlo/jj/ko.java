package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ko implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18949a;

    public ko(t9 t9Var, dv dvVar) {
        this.f18949a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qn.a) obj).getClass();
        return new lo(this.f18949a);
    }
}
