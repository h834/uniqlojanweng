package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class x20 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20128a;

    public x20(t9 t9Var) {
        this.f20128a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        NewWebLoginActivity newWebLoginActivity = (NewWebLoginActivity) obj;
        newWebLoginActivity.getClass();
        return new d60(this.f20128a, newWebLoginActivity);
    }
}
