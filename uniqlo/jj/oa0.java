package jj;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductTaxonomy;
import com.fastretailing.data.product.entity.ProductTaxonomyResult;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class oa0 implements dagger.android.a, yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final oa0 f19266a = new oa0();

    @Override // yq.j
    public Object apply(Object obj) {
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return wq.p.f(new ProductTaxonomy(it.getStatus(), (ProductTaxonomyResult) it.getResult()));
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }
}
