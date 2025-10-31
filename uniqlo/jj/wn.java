package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wn implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20100a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20101b;

    public wn(t9 t9Var, dv dvVar) {
        this.f20100a = t9Var;
        this.f20101b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.b) obj).getClass();
        return new xn(this.f20100a, this.f20101b);
    }
}
