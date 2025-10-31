package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class v implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19973a;

    public v(t9 t9Var, s8 s8Var) {
        this.f19973a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((go.b) obj).getClass();
        return new w(this.f19973a);
    }
}
