package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yx implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20254a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20255b;

    public yx(t9 t9Var, d60 d60Var) {
        this.f20254a = t9Var;
        this.f20255b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((dp.m) obj).getClass();
        return new zx(this.f20254a, this.f20255b);
    }
}
