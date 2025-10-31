package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class w70 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20073a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f20074b;

    public w70(t9 t9Var, m90 m90Var) {
        this.f20073a = t9Var;
        this.f20074b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.p0) obj).getClass();
        return new x70(this.f20073a, this.f20074b);
    }
}
