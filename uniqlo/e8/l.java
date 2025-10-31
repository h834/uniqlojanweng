package e8;

import com.fastretailing.data.inventory.entity.StoreInventoryV2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InventoryDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class l<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12614a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f<Object, Object> f12615b;

    public l(String str, f<Object, Object> fVar) {
        this.f12614a = str;
        this.f12615b = fVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        StoreInventoryV2 it = (StoreInventoryV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(this.f12614a, this.f12615b.f12598d.a(it));
    }
}
