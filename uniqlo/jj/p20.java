package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p20 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19319a;

    public p20(t9 t9Var, o20 o20Var) {
        this.f19319a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((zn.g) obj).getClass();
        return new q20(this.f19319a);
    }
}
