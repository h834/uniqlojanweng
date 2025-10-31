package e8;

import com.fastretailing.data.inventory.entity.StoreInventory;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InventoryDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class c<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b<Object, Object> f12584b;

    public c(b bVar, String str) {
        this.f12583a = str;
        this.f12584b = bVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        StoreInventory it = (StoreInventory) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(this.f12583a, this.f12584b.f12571c.a(it));
    }
}
