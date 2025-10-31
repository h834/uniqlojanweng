package jj;

import com.uniqlo.ja.catalogue.view.mobile.deeplink.DeepLinkActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bj implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18196a;

    public bj(t9 t9Var) {
        this.f18196a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        DeepLinkActivity deepLinkActivity = (DeepLinkActivity) obj;
        deepLinkActivity.getClass();
        return new mm(this.f18196a, deepLinkActivity);
    }
}
