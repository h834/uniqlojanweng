package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class r3 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19482a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19483b;

    public r3(t9 t9Var, s8 s8Var) {
        this.f19482a = t9Var;
        this.f19483b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.b) obj).getClass();
        return new s3(this.f19482a, this.f19483b);
    }
}
