package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class uh implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19945a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19946b;

    public uh(t9 t9Var, mm mmVar) {
        this.f19945a = t9Var;
        this.f19946b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.g) obj).getClass();
        return new vh(this.f19945a, this.f19946b);
    }
}
