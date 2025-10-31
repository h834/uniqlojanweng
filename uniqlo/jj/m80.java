package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class m80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19055a;

    /* renamed from: b, reason: collision with root package name */
    public final m90 f19056b;

    public m80(t9 t9Var, m90 m90Var) {
        this.f19055a = t9Var;
        this.f19056b = m90Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ap.g) obj).getClass();
        return new n80(this.f19055a, this.f19056b);
    }
}
