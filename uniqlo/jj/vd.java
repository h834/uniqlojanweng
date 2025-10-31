package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20016a;

    public vd(t9 t9Var, mm mmVar) {
        this.f20016a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((pn.a) obj).getClass();
        return new wd(this.f20016a);
    }
}
