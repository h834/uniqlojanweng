package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class eq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18505a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18506b;

    public eq(t9 t9Var, dv dvVar) {
        this.f18505a = t9Var;
        this.f18506b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((co.a) obj).getClass();
        return new fq(this.f18505a, this.f18506b);
    }
}
