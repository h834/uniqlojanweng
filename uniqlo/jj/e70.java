package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class e70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18469a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18470b;

    public e70(t9 t9Var, da0 da0Var) {
        this.f18469a = t9Var;
        this.f18470b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.j) obj).getClass();
        return new f70(this.f18469a, this.f18470b);
    }
}
