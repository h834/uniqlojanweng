package hk;

import com.fastretailing.data.coupon.entity.CouponUnreads;
import com.fastretailing.data.coupon.entity.CouponUnreadsResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.o;
import zr.q;

/* compiled from: UnreadCouponMapper.kt */
/* loaded from: classes2.dex */
public final class c implements x<Integer, CouponUnreads> {
    @NotNull
    public static Integer d(@NotNull CouponUnreads entity) {
        int i10;
        Integer count;
        Intrinsics.checkNotNullParameter(entity, "entity");
        CouponUnreadsResult result = entity.getResult();
        if (result != null && (count = result.getCount()) != null) {
            i10 = count.intValue();
        } else {
            i10 = 0;
        }
        return Integer.valueOf(i10);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ Integer a(CouponUnreads couponUnreads) {
        return d(couponUnreads);
    }

    @Override // w7.x
    @NotNull
    public final List<Integer> b(@NotNull List<? extends CouponUnreads> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends CouponUnreads> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(d((CouponUnreads) it.next()).intValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CouponUnreads entity = (CouponUnreads) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(d(entity));
    }
}
