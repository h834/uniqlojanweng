package x8;

import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.StoreDetail;
import com.fastretailing.data.store.entity.StoreDetailResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import zr.z;

/* compiled from: StoreDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final b<T, R> f35177a = new b<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        String str;
        List<Store> items;
        Store store;
        boolean z10;
        StoreDetail it = (StoreDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StoreDetailResult result = it.getResult();
        if (result != null && (items = result.getItems()) != null && (store = (Store) z.v(items)) != null) {
            StringBuilder sb2 = new StringBuilder();
            String businessStatusShortComment = store.getBusinessStatusShortComment();
            boolean z11 = false;
            if (businessStatusShortComment != null && businessStatusShortComment.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                sb2.append("(");
                sb2.append(store.getBusinessStatusShortComment());
                sb2.append(") ");
            }
            String irregularOpenTimeShortComment = store.getIrregularOpenTimeShortComment();
            if (irregularOpenTimeShortComment == null || irregularOpenTimeShortComment.length() == 0) {
                z11 = true;
            }
            if (!z11) {
                sb2.append("(");
                sb2.append(store.getIrregularOpenTimeShortComment());
                sb2.append(") ");
            }
            String storeName = store.getStoreName();
            if (storeName == null) {
                storeName = "";
            }
            sb2.append(storeName);
            str = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
