package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p4 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19323a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19324b;

    public p4(t9 t9Var, s8 s8Var) {
        this.f19323a = t9Var;
        this.f19324b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((yo.h) obj).getClass();
        return new q4(this.f19323a, this.f19324b);
    }
}
