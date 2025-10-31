package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class g60 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18621a;

    public g60(t9 t9Var, v60 v60Var) {
        this.f18621a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((s9.c0) obj).getClass();
        return new h60(this.f18621a);
    }
}
