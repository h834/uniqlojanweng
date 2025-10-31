package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class uq implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19958a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19959b;

    public uq(t9 t9Var, dv dvVar) {
        this.f19958a = t9Var;
        this.f19959b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((lo.b) obj).getClass();
        return new vq(this.f19958a, this.f19959b);
    }
}
