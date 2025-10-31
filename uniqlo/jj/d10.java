package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class d10 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18292a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18293b;

    public d10(t9 t9Var, d60 d60Var) {
        this.f18292a = t9Var;
        this.f18293b = d60Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((yo.h) obj).getClass();
        return new e10(this.f18292a, this.f18293b);
    }
}
