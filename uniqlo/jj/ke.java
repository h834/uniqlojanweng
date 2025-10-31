package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ke implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18936a;

    public ke(t9 t9Var, mm mmVar) {
        this.f18936a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((tn.a) obj).getClass();
        return new le(this.f18936a);
    }
}
