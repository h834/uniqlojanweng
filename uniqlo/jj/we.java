package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class we implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20089a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20090b;

    public we(t9 t9Var, mm mmVar) {
        this.f20089a = t9Var;
        this.f20090b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vo.b) obj).getClass();
        return new xe(this.f20089a, this.f20090b);
    }
}
