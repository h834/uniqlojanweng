package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class oh implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19280a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19281b;

    public oh(t9 t9Var, mm mmVar) {
        this.f19280a = t9Var;
        this.f19281b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((vo.a) obj).getClass();
        return new ph(this.f19280a, this.f19281b);
    }
}
