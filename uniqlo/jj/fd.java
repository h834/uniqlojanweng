package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18560a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18561b;

    public fd(t9 t9Var, mm mmVar) {
        this.f18560a = t9Var;
        this.f18561b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.d) obj).getClass();
        return new gd(this.f18560a, this.f18561b);
    }
}
