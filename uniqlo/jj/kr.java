package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kr implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18953a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18954b;

    public kr(t9 t9Var, dv dvVar) {
        this.f18953a = t9Var;
        this.f18954b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((bp.m) obj).getClass();
        return new lr(this.f18953a, this.f18954b);
    }
}
