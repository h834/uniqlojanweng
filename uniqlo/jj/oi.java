package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class oi implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19282a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19283b;

    public oi(t9 t9Var, mm mmVar) {
        this.f19282a = t9Var;
        this.f19283b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new pi(this.f19282a, this.f19283b);
    }
}
