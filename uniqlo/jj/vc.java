package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20014a;

    public vc(t9 t9Var, mm mmVar) {
        this.f20014a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.a) obj).getClass();
        return new wc(this.f20014a);
    }
}
