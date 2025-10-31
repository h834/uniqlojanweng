package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class k60 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18918a;

    public k60(t9 t9Var, qd0 qd0Var) {
        this.f18918a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ap.a) obj).getClass();
        return new l60(this.f18918a);
    }
}
