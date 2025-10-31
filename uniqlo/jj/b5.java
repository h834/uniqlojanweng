package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b5 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18164a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18165b;

    public b5(t9 t9Var, s8 s8Var) {
        this.f18164a = t9Var;
        this.f18165b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ap.g) obj).getClass();
        return new c5(this.f18164a, this.f18165b);
    }
}
