package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rd implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19509a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19510b;

    public rd(t9 t9Var, mm mmVar) {
        this.f19509a = t9Var;
        this.f19510b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ln.a) obj).getClass();
        return new sd(this.f19509a, this.f19510b);
    }
}
