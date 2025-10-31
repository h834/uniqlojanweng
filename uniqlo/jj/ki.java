package jj;

import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ki implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18942a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18943b;

    public ki(t9 t9Var, mm mmVar) {
        this.f18942a = t9Var;
        this.f18943b = mmVar;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((ap.g) obj).getClass();
        return new li(this.f18942a, this.f18943b);
    }
}
