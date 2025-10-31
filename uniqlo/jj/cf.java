package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class cf implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18259a;

    public cf(t9 t9Var, mm mmVar) {
        this.f18259a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.b) obj).getClass();
        return new df(this.f18259a);
    }
}
