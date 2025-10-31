package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kf implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18938a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18939b;

    public kf(t9 t9Var, mm mmVar) {
        this.f18938a = t9Var;
        this.f18939b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.v2) obj).getClass();
        return new lf(this.f18938a, this.f18939b);
    }
}
