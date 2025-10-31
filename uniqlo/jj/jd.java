package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18866a;

    public jd(t9 t9Var, mm mmVar) {
        this.f18866a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((nn.a) obj).getClass();
        return new kd(this.f18866a);
    }
}
