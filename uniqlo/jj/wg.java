package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wg implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20092a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20093b;

    public wg(t9 t9Var, mm mmVar) {
        this.f20092a = t9Var;
        this.f20093b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((so.b) obj).getClass();
        return new xg(this.f20092a, this.f20093b);
    }
}
