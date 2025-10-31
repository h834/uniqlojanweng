package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class si implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19633a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19634b;

    public si(t9 t9Var, mm mmVar) {
        this.f19633a = t9Var;
        this.f19634b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((lo.b) obj).getClass();
        return new ti(this.f19633a, this.f19634b);
    }
}
