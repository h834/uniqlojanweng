package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18727a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18728b;

    public hd(t9 t9Var, mm mmVar) {
        this.f18727a = t9Var;
        this.f18728b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((kn.a) obj).getClass();
        return new id(this.f18727a, this.f18728b);
    }
}
