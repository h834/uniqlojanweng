package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class l00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18968a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18969b;

    public l00(t9 t9Var, d60 d60Var) {
        this.f18968a = t9Var;
        this.f18969b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((po.p) obj).getClass();
        return new m00(this.f18968a, this.f18969b);
    }
}
