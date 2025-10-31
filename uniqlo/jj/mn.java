package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mn implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19140a;

    public mn(t9 t9Var, dv dvVar) {
        this.f19140a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.d) obj).getClass();
        return new nn(this.f19140a);
    }
}
