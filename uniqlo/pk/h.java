package pk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import xl.y;
import xl.y0;
import zr.z;

/* compiled from: FavoriteSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class h<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final h<T, R> f27562a = new h<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        List list;
        y product = (y) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        List<y0> list2 = product.f36184m;
        if (list2 != null) {
            list = z.G(new g(), list2);
        } else {
            list = null;
        }
        return y.a(product, list, null, null, false, -4097, 8191);
    }
}
