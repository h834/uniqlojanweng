package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bp implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18203a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18204b;

    public bp(t9 t9Var, dv dvVar) {
        this.f18203a = t9Var;
        this.f18204b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((in.l) obj).getClass();
        return new cp(this.f18203a, this.f18204b);
    }
}
