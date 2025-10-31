package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class f4 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18531a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18532b;

    public f4(t9 t9Var, s8 s8Var) {
        this.f18531a = t9Var;
        this.f18532b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vo.a) obj).getClass();
        return new g4(this.f18531a, this.f18532b);
    }
}
