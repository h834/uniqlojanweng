package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sh implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19632a;

    public sh(t9 t9Var, mm mmVar) {
        this.f19632a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((cp.a) obj).getClass();
        return new th(this.f19632a);
    }
}
