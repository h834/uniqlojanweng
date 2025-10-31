package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class w60 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20070a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f20071b;

    public w60(t9 t9Var, da0 da0Var) {
        this.f20070a = t9Var;
        this.f20071b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.a) obj).getClass();
        return new x60(this.f20070a, this.f20071b);
    }
}
