package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class af implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18118a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18119b;

    public af(t9 t9Var, mm mmVar) {
        this.f18118a = t9Var;
        this.f18119b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ao.m) obj).getClass();
        return new bf(this.f18118a, this.f18119b);
    }
}
