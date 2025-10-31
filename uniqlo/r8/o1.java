package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductStyleHintResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class o1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1<Object, Object, Object> f29357a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29358b;

    public o1(z1<Object, Object, Object> z1Var, String str) {
        this.f29357a = z1Var;
        this.f29358b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        int i10;
        Integer d5;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProductStyleHintResult productStyleHintResult = (ProductStyleHintResult) it.getResult();
        if (productStyleHintResult != null) {
            z1<Object, Object, Object> z1Var = this.f29357a;
            tr.b<Pair<String, Object>> bVar = z1Var.h;
            Object a10 = z1Var.f29484c.a(productStyleHintResult);
            String str = this.f29358b;
            bVar.c(new Pair<>(str, a10));
            w7.z pagination = productStyleHintResult.getPagination();
            if (pagination != null && (d5 = pagination.d()) != null) {
                i10 = d5.intValue();
            } else {
                i10 = 0;
            }
            z1Var.f29489i.c(new Pair<>(str, Integer.valueOf(i10)));
        }
    }
}
