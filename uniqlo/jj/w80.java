package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class w80 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20076a;

    public w80(t9 t9Var, v60 v60Var) {
        this.f20076a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((r9.f) obj).getClass();
        return new x80(this.f20076a);
    }
}
