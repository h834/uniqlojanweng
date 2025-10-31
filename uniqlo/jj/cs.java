package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class cs implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18276a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18277b;

    public cs(t9 t9Var, dv dvVar) {
        this.f18276a = t9Var;
        this.f18277b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vo.b) obj).getClass();
        return new ds(this.f18276a, this.f18277b);
    }
}
