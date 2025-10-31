package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class og implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19279a;

    public og(t9 t9Var, mm mmVar) {
        this.f19279a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((to.a) obj).getClass();
        return new pg(this.f19279a);
    }
}
