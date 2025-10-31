package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gr implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18675a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18676b;

    public gr(t9 t9Var, dv dvVar) {
        this.f18675a = t9Var;
        this.f18676b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.h1) obj).getClass();
        return new hr(this.f18675a, this.f18676b);
    }
}
