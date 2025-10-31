package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qe implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19439a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19440b;

    public qe(t9 t9Var, mm mmVar) {
        this.f19439a = t9Var;
        this.f19440b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.c) obj).getClass();
        return new re(this.f19439a, this.f19440b);
    }
}
