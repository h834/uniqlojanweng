package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ui implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19947a;

    public ui(t9 t9Var, mm mmVar) {
        this.f19947a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.e) obj).getClass();
        return new vi(this.f19947a);
    }
}
