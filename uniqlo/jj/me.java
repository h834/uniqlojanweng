package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class me implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19088a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19089b;

    public me(t9 t9Var, mm mmVar) {
        this.f19088a = t9Var;
        this.f19089b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vn.b) obj).getClass();
        return new ne(this.f19088a, this.f19089b);
    }
}
