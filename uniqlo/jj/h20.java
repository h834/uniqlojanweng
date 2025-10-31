package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class h20 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18698a;

    /* renamed from: b, reason: collision with root package name */
    public final g20 f18699b;

    public h20(t9 t9Var, g20 g20Var) {
        this.f18698a = t9Var;
        this.f18699b = g20Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.nativelogin.a) obj).getClass();
        return new i20(this.f18698a, this.f18699b);
    }
}
