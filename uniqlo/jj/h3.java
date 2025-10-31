package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class h3 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18700a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18701b;

    public h3(t9 t9Var, s8 s8Var) {
        this.f18700a = t9Var;
        this.f18701b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.d0) obj).getClass();
        return new i3(this.f18700a, this.f18701b);
    }
}
