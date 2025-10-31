package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ub implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19932a;

    public ub(t9 t9Var, tb tbVar) {
        this.f19932a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((v9.e) obj).getClass();
        return new vb(this.f19932a);
    }
}
