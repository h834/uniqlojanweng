package r8;

import com.fastretailing.data.product.entity.ProductStylesResponseV2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class n2<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t2<Object> f29351a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29352b;

    public n2(t2<Object> t2Var, String str) {
        this.f29351a = t2Var;
        this.f29352b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        ProductStylesResponseV2 it = (ProductStylesResponseV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        t2<Object> t2Var = this.f29351a;
        t2Var.f29452c.c(new Pair<>(this.f29352b, t2Var.f29451b.a(it.getResult())));
    }
}
