package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qi implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19447a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19448b;

    public qi(t9 t9Var, mm mmVar) {
        this.f19447a = t9Var;
        this.f19448b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qj.a) obj).getClass();
        return new ri(this.f19447a, this.f19448b);
    }
}
