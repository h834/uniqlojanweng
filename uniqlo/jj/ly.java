package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ly implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19029a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19030b;

    public ly(t9 t9Var, d60 d60Var) {
        this.f19029a = t9Var;
        this.f19030b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vo.b) obj).getClass();
        return new my(this.f19029a, this.f19030b);
    }
}
