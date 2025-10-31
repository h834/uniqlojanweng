package r8;

import com.fastretailing.data.product.entity.ProductStylesResponseV2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class o2<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t2<Object> f29359a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29360b;

    public o2(t2<Object> t2Var, String str) {
        this.f29359a = t2Var;
        this.f29360b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        ProductStylesResponseV2 it = (ProductStylesResponseV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        t2<Object> t2Var = this.f29359a;
        t2Var.f29453d.c(new Pair<>(this.f29360b, t2Var.f29451b.a(it.getResult())));
    }
}
