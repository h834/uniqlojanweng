package e8;

import ag.x;
import com.fastretailing.data.inventory.entity.StoreInventoryV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import wq.p;

/* compiled from: InventoryDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class g<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object, Object> f12607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12608b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<String> f12609c;

    public g(f<Object, Object> fVar, String str, List<String> list, String str2) {
        this.f12607a = fVar;
        this.f12608b = str;
        this.f12609c = list;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        StoreInventoryV2 storeInventoryV2 = (StoreInventoryV2) obj;
        Intrinsics.checkNotNullParameter(storeInventoryV2, "storeInventoryV2");
        f<Object, Object> fVar = this.f12607a;
        fVar.getClass();
        return x.d(new ir.f(new ir.n(new ir.n(p.f(storeInventoryV2), new k(this.f12609c)), new l(this.f12608b, fVar)), new m(fVar)), "ignoreElement(...)");
    }
}
