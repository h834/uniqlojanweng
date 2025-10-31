package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class eo implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18501a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18502b;

    public eo(t9 t9Var, dv dvVar) {
        this.f18501a = t9Var;
        this.f18502b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((nn.f) obj).getClass();
        return new fo(this.f18501a, this.f18502b);
    }
}
