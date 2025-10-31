package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class se implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19626a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19627b;

    public se(t9 t9Var, mm mmVar) {
        this.f19626a = t9Var;
        this.f19627b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.j) obj).getClass();
        return new te(this.f19626a, this.f19627b);
    }
}
