package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kn implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18948a;

    public kn(t9 t9Var, dv dvVar) {
        this.f18948a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.a) obj).getClass();
        return new ln(this.f18948a);
    }
}
