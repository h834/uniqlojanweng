package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yg implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20228a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20229b;

    public yg(t9 t9Var, mm mmVar) {
        this.f20228a = t9Var;
        this.f20229b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.o0) obj).getClass();
        return new zg(this.f20228a, this.f20229b);
    }
}
