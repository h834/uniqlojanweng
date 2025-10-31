package e8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductStock;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InventoryDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class i<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object, Object> f12611a;

    public i(f<Object, Object> fVar) {
        this.f12611a = fVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        SPAResponseT<Map<String, ProductStock>> it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f12611a.f12599e.a(it);
    }
}
