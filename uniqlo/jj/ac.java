package jj;

import com.uniqlo.ja.catalogue.view.mobile.cart.CartActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ac implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18108a;

    public ac(t9 t9Var) {
        this.f18108a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        CartActivity cartActivity = (CartActivity) obj;
        cartActivity.getClass();
        return new cc(this.f18108a, cartActivity);
    }
}
