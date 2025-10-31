package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class zd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20295a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20296b;

    public zd(t9 t9Var, mm mmVar) {
        this.f20295a = t9Var;
        this.f20296b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((on.d) obj).getClass();
        return new ae(this.f20295a, this.f20296b);
    }
}
