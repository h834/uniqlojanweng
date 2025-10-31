package jj;

import com.uniqlo.ja.catalogue.view.mobile.web.WebViewActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ce0 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18258a;

    public ce0(t9 t9Var) {
        this.f18258a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        WebViewActivity webViewActivity = (WebViewActivity) obj;
        webViewActivity.getClass();
        return new ee0(this.f18258a, webViewActivity);
    }
}
