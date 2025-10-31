package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ur implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19960a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19961b;

    public ur(t9 t9Var, dv dvVar) {
        this.f19960a = t9Var;
        this.f19961b = dvVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ap.g) obj).getClass();
        return new vr(this.f19960a, this.f19961b);
    }
}
