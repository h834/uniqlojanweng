package e8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductStock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InventoryDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class h<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final h<T, R> f12610a = new h<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = (Map) it.getResult();
        if (map != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((CharSequence) entry.getKey()).length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap2.size());
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                arrayList.add((ProductStock) linkedHashMap.put(entry2.getKey(), entry2.getValue()));
            }
        }
        return new SPAResponseT(it.getStatus(), linkedHashMap);
    }
}
