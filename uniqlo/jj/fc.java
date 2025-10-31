package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18557a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18558b;

    public fc(t9 t9Var, mm mmVar) {
        this.f18557a = t9Var;
        this.f18558b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((qo.a) obj).getClass();
        return new gc(this.f18557a, this.f18558b);
    }
}
