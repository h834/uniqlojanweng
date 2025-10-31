package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* renamed from: jj.if, reason: invalid class name */
/* loaded from: classes2.dex */
public final class Cif implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18805a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18806b;

    public Cif(t9 t9Var, mm mmVar) {
        this.f18805a = t9Var;
        this.f18806b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((fo.t0) obj).getClass();
        return new jf(this.f18805a, this.f18806b);
    }
}
