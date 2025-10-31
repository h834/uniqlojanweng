package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class a2 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18083a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18084b;

    public a2(t9 t9Var, s8 s8Var) {
        this.f18083a = t9Var;
        this.f18084b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vo.b) obj).getClass();
        return new b2(this.f18083a, this.f18084b);
    }
}
