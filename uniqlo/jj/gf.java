package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gf implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18656a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18657b;

    public gf(t9 t9Var, mm mmVar) {
        this.f18656a = t9Var;
        this.f18657b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bo.a) obj).getClass();
        return new hf(this.f18656a, this.f18657b);
    }
}
