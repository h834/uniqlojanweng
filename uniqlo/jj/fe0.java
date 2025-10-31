package jj;

import com.uniqlo.ja.catalogue.optout.view.mobile.withdrawn.WithdrawnActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class fe0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18564a;

    public fe0(t9 t9Var) {
        this.f18564a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((WithdrawnActivity) obj).getClass();
        return new ge0(this.f18564a);
    }
}
