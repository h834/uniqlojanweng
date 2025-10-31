package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductStyleBookResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class k1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1<Object, Object, Object> f29255a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29256b;

    public k1(z1<Object, Object, Object> z1Var, String str) {
        this.f29255a = z1Var;
        this.f29256b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProductStyleBookResult productStyleBookResult = (ProductStyleBookResult) it.getResult();
        if (productStyleBookResult != null) {
            z1<Object, Object, Object> z1Var = this.f29255a;
            z1Var.f29487f.c(new Pair<>(this.f29256b, z1Var.f29483b.a(productStyleBookResult)));
        }
    }
}
