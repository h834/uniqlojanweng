package jj;

import com.uniqlo.ja.catalogue.view.mobile.nativelogin.NativeLoginActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b20 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18159a;

    public b20(t9 t9Var) {
        this.f18159a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        NativeLoginActivity nativeLoginActivity = (NativeLoginActivity) obj;
        nativeLoginActivity.getClass();
        return new g20(this.f18159a, nativeLoginActivity);
    }
}
