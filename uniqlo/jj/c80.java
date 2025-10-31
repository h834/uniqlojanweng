package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class c80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18241a;

    public c80(t9 t9Var, da0 da0Var) {
        this.f18241a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ro.a) obj).getClass();
        return new d80(this.f18241a);
    }
}
