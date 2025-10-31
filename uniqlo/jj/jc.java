package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jc implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18864a;

    public jc(t9 t9Var, mm mmVar) {
        this.f18864a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((hn.a) obj).getClass();
        return new kc(this.f18864a);
    }
}
