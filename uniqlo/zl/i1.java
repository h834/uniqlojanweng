package zl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38663a;

    public i1(j0 j0Var) {
        this.f38663a = j0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        am.f products = (am.f) obj;
        Intrinsics.checkNotNullParameter(products, "products");
        if (!(!products.b().isEmpty())) {
            products = null;
        }
        this.f38663a.f38693r = products;
    }
}
