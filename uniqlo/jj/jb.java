package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jb implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18861a;

    public jb(t9 t9Var, gb gbVar) {
        this.f18861a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((p9.c0) obj).getClass();
        return new kb(this.f18861a);
    }
}
