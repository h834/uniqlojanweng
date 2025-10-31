package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19193a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19194b;

    public nc(t9 t9Var, mm mmVar) {
        this.f19193a = t9Var;
        this.f19194b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.a) obj).getClass();
        return new oc(this.f19193a, this.f19194b);
    }
}
