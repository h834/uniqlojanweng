package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class oa implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19265a;

    public oa(t9 t9Var, gb gbVar) {
        this.f19265a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((p9.c) obj).getClass();
        return new pa(this.f19265a);
    }
}
