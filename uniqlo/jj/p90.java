package jj;

import com.uniqlo.ja.catalogue.view.mobile.productsearch.ProductSearchActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p90 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19337a;

    public p90(t9 t9Var) {
        this.f19337a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ProductSearchActivity productSearchActivity = (ProductSearchActivity) obj;
        productSearchActivity.getClass();
        return new da0(this.f19337a, productSearchActivity);
    }
}
