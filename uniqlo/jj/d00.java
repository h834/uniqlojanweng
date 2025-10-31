package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class d00 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18289a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18290b;

    public d00(t9 t9Var, d60 d60Var) {
        this.f18289a = t9Var;
        this.f18290b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.o0) obj).getClass();
        return new e00(this.f18289a, this.f18290b);
    }
}
