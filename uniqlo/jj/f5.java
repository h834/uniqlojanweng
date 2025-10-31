package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class f5 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18534a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18535b;

    public f5(t9 t9Var, s8 s8Var) {
        this.f18534a = t9Var;
        this.f18535b = s8Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((com.uniqlo.ja.catalogue.view.mobile.web.a) obj).getClass();
        return new g5(this.f18534a, this.f18535b);
    }
}
