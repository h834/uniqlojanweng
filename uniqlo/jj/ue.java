package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ue implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19941a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19942b;

    public ue(t9 t9Var, mm mmVar) {
        this.f19941a = t9Var;
        this.f19942b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.l) obj).getClass();
        return new ve(this.f19941a, this.f19942b);
    }
}
