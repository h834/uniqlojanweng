package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fx implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18589a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18590b;

    public fx(t9 t9Var, d60 d60Var) {
        this.f18589a = t9Var;
        this.f18590b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((nn.f) obj).getClass();
        return new gx(this.f18589a, this.f18590b);
    }
}
