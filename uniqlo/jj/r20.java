package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class r20 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19480a;

    /* renamed from: b, reason: collision with root package name */
    public final o20 f19481b;

    public r20(t9 t9Var, o20 o20Var) {
        this.f19480a = t9Var;
        this.f19481b = o20Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((zn.h) obj).getClass();
        return new s20(this.f19480a, this.f19481b);
    }
}
