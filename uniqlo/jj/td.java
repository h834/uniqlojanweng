package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class td implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19865a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19866b;

    public td(t9 t9Var, mm mmVar) {
        this.f19865a = t9Var;
        this.f19866b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((nn.f) obj).getClass();
        return new ud(this.f19865a, this.f19866b);
    }
}
