package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class an implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18128a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18129b;

    public an(t9 t9Var, dv dvVar) {
        this.f18128a = t9Var;
        this.f18129b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((hn.e) obj).getClass();
        return new bn(this.f18128a, this.f18129b);
    }
}
