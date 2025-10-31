package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ym implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20238a;

    public ym(t9 t9Var, dv dvVar) {
        this.f20238a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((hn.a) obj).getClass();
        return new zm(this.f20238a);
    }
}
