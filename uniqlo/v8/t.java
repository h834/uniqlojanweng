package v8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.StoreProductsRankingResult;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class t<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Object, Object, Object, Object> f33185a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33186b;

    public t(l<Object, Object, Object, Object> lVar, String str) {
        this.f33185a = lVar;
        this.f33186b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        SPAResponseT<StoreProductsRankingResult> response = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        l<Object, Object, Object, Object> lVar = this.f33185a;
        lVar.f33146y.b(lVar.f33134l.a(response), this.f33186b);
    }
}
