package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class h implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18689a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18690b;

    public h(t9 t9Var, s8 s8Var) {
        this.f18689a = t9Var;
        this.f18690b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.a) obj).getClass();
        return new i(this.f18689a, this.f18690b);
    }
}
