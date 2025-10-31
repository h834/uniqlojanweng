package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class mi implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19094a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19095b;

    public mi(t9 t9Var, mm mmVar) {
        this.f19094a = t9Var;
        this.f19095b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.v) obj).getClass();
        return new ni(this.f19094a, this.f19095b);
    }
}
