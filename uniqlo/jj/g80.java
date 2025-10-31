package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class g80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18626a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18627b;

    public g80(t9 t9Var, da0 da0Var) {
        this.f18626a = t9Var;
        this.f18627b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.h1) obj).getClass();
        return new h80(this.f18626a, this.f18627b);
    }
}
