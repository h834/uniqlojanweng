package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductStyleHintResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class l1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1<Object, Object, Object> f29264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29265b;

    public l1(z1<Object, Object, Object> z1Var, String str) {
        this.f29264a = z1Var;
        this.f29265b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        int i10;
        Integer d5;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProductStyleHintResult productStyleHintResult = (ProductStyleHintResult) it.getResult();
        if (productStyleHintResult != null) {
            tr.a<Pair<String, Integer>> aVar = this.f29264a.f29489i;
            w7.z pagination = productStyleHintResult.getPagination();
            if (pagination != null && (d5 = pagination.d()) != null) {
                i10 = d5.intValue();
            } else {
                i10 = 0;
            }
            aVar.c(new Pair<>(this.f29265b, Integer.valueOf(i10)));
        }
    }
}
