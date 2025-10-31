package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yh implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20230a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20231b;

    public yh(t9 t9Var, mm mmVar) {
        this.f20230a = t9Var;
        this.f20231b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((yo.h) obj).getClass();
        return new zh(this.f20230a, this.f20231b);
    }
}
