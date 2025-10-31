package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ge implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18653a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18654b;

    public ge(t9 t9Var, mm mmVar) {
        this.f18653a = t9Var;
        this.f18654b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((sn.j) obj).getClass();
        return new he(this.f18653a, this.f18654b);
    }
}
