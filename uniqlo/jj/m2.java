package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class m2 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19039a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19040b;

    public m2(t9 t9Var, s8 s8Var) {
        this.f19039a = t9Var;
        this.f19040b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ko.j) obj).getClass();
        return new n2(this.f19039a, this.f19040b);
    }
}
