package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vo implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20031a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20032b;

    public vo(t9 t9Var, dv dvVar) {
        this.f20031a = t9Var;
        this.f20032b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((xn.b) obj).getClass();
        return new wo(this.f20031a, this.f20032b);
    }
}
