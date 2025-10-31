package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class a80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18100a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18101b;

    public a80(t9 t9Var, da0 da0Var) {
        this.f18100a = t9Var;
        this.f18101b = da0Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((po.p) obj).getClass();
        return new b80(this.f18100a, this.f18101b);
    }
}
