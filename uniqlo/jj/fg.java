package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fg implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18566a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18567b;

    public fg(t9 t9Var, mm mmVar) {
        this.f18566a = t9Var;
        this.f18567b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ho.e) obj).getClass();
        return new gg(this.f18566a, this.f18567b);
    }
}
