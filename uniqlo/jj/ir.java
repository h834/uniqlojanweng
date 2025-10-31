package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ir implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18820a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18821b;

    public ir(t9 t9Var, dv dvVar) {
        this.f18820a = t9Var;
        this.f18821b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vo.a) obj).getClass();
        return new jr(this.f18820a, this.f18821b);
    }
}
