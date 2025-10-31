package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n4 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19175a;

    public n4(t9 t9Var, s8 s8Var) {
        this.f19175a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((cp.o) obj).getClass();
        return new o4(this.f19175a);
    }
}
