package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ih implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18809a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18810b;

    public ih(t9 t9Var, mm mmVar) {
        this.f18809a = t9Var;
        this.f18810b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xo.c) obj).getClass();
        return new jh(this.f18809a, this.f18810b);
    }
}
