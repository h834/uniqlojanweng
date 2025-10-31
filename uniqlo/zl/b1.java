package zl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38528a;

    public b1(j0 j0Var) {
        this.f38528a = j0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean z10;
        am.f products = (am.f) obj;
        Intrinsics.checkNotNullParameter(products, "products");
        List<am.h> list = products.f1263f;
        if (list != null && !list.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!(!z10)) {
            products = null;
        }
        this.f38528a.f38693r = products;
    }
}
