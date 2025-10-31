package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class k1 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18903a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18904b;

    public k1(t9 t9Var, s8 s8Var) {
        this.f18903a = t9Var;
        this.f18904b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.p) obj).getClass();
        return new l1(this.f18903a, this.f18904b);
    }
}
