package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class v0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19974a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19975b;

    public v0(t9 t9Var, s8 s8Var) {
        this.f19974a = t9Var;
        this.f19975b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((nn.f) obj).getClass();
        return new w0(this.f19974a, this.f19975b);
    }
}
