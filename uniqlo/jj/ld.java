package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ld implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18999a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19000b;

    public ld(t9 t9Var, mm mmVar) {
        this.f18999a = t9Var;
        this.f19000b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.b) obj).getClass();
        return new md(this.f18999a, this.f19000b);
    }
}
