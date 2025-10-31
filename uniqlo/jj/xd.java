package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class xd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20154a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20155b;

    public xd(t9 t9Var, mm mmVar) {
        this.f20154a = t9Var;
        this.f20155b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((on.a) obj).getClass();
        return new yd(this.f20154a, this.f20155b);
    }
}
