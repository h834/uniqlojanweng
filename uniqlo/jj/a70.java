package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class a70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18097a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18098b;

    public a70(t9 t9Var, da0 da0Var) {
        this.f18097a = t9Var;
        this.f18098b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.b) obj).getClass();
        return new b70(this.f18097a, this.f18098b);
    }
}
