package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20292a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20293b;

    public zc(t9 t9Var, mm mmVar) {
        this.f20292a = t9Var;
        this.f20293b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.e) obj).getClass();
        return new ad(this.f20292a, this.f20293b);
    }
}
