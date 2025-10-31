package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ie implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18803a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18804b;

    public ie(t9 t9Var, mm mmVar) {
        this.f18803a = t9Var;
        this.f18804b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.p) obj).getClass();
        return new je(this.f18803a, this.f18804b);
    }
}
