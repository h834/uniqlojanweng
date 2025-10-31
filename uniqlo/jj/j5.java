package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class j5 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18846a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18847b;

    public j5(t9 t9Var, s8 s8Var) {
        this.f18846a = t9Var;
        this.f18847b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((lo.b) obj).getClass();
        return new k5(this.f18846a, this.f18847b);
    }
}
