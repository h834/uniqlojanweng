package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class g2 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18603a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18604b;

    public g2(t9 t9Var, s8 s8Var) {
        this.f18603a = t9Var;
        this.f18604b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.t0) obj).getClass();
        return new h2(this.f18603a, this.f18604b);
    }
}
