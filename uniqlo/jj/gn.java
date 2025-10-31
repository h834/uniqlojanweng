package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gn implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18667a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18668b;

    public gn(t9 t9Var, dv dvVar) {
        this.f18667a = t9Var;
        this.f18668b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((jn.a) obj).getClass();
        return new hn(this.f18667a, this.f18668b);
    }
}
