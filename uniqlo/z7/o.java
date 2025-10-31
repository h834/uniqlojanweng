package z7;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.coupon.entity.CouponImageItem;
import com.fastretailing.data.coupon.entity.CouponItem;
import com.fastretailing.data.coupon.entity.CouponItemSpa;
import com.fastretailing.data.coupon.entity.CouponUsageData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import zr.z;

/* compiled from: CouponDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class o<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s<Object, Object, Object> f38112a;

    public o(s<Object, Object, Object> sVar) {
        this.f38112a = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.e
    public final void accept(Object obj) {
        Integer num;
        String str;
        CouponItemSpa copy;
        SPAResponseT couponList = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(couponList, "couponList");
        List list = (List) couponList.getResult();
        if (list != null) {
            List<CouponItemSpa> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            for (CouponItemSpa couponItemSpa : list2) {
                copy = couponItemSpa.copy((r36 & 1) != 0 ? couponItemSpa.redeemedFlag : null, (r36 & 2) != 0 ? couponItemSpa.amount : null, (r36 & 4) != 0 ? couponItemSpa.description : null, (r36 & 8) != 0 ? couponItemSpa.availableShop : null, (r36 & 16) != 0 ? couponItemSpa.notes : null, (r36 & 32) != 0 ? couponItemSpa.currency : null, (r36 & 64) != 0 ? couponItemSpa.endTime : null, (r36 & 128) != 0 ? couponItemSpa.environments : null, (r36 & 256) != 0 ? couponItemSpa.free : null, (r36 & 512) != 0 ? couponItemSpa.f7985id : null, (r36 & 1024) != 0 ? couponItemSpa.imageUrl : null, (r36 & 2048) != 0 ? couponItemSpa.isValid : null, (r36 & 4096) != 0 ? couponItemSpa.name : null, (r36 & 8192) != 0 ? couponItemSpa.startTime : null, (r36 & 16384) != 0 ? couponItemSpa.type : null, (r36 & 32768) != 0 ? couponItemSpa.activeTime : null, (r36 & 65536) != 0 ? couponItemSpa.usedDate : null, (r36 & 131072) != 0 ? couponItemSpa.memberCouponId : couponItemSpa.getMemberCouponId());
                arrayList.add(new Pair(copy, new CouponUsageData(null, null, null, null)));
            }
            List M = z.M(arrayList);
            if (M != null) {
                s<Object, Object, Object> sVar = this.f38112a;
                sVar.h.c(Boolean.TRUE);
                List<Pair> list3 = M;
                ArrayList arrayList2 = new ArrayList(zr.q.i(list3));
                for (Pair pair : list3) {
                    CouponItemSpa couponItemSpa2 = (CouponItemSpa) pair.f21784a;
                    Long activeTime = couponItemSpa2.getActiveTime();
                    if (activeTime != null) {
                        num = Integer.valueOf((int) activeTime.longValue());
                    } else {
                        num = null;
                    }
                    String name = couponItemSpa2.getName();
                    String id2 = couponItemSpa2.getId();
                    String availableShop = couponItemSpa2.getAvailableShop();
                    String description = couponItemSpa2.getDescription();
                    String notes = couponItemSpa2.getNotes();
                    CouponItemSpa.Currency currency = couponItemSpa2.getCurrency();
                    if (currency != null) {
                        str = currency.getCode();
                    } else {
                        str = null;
                    }
                    arrayList2.add(new Pair(new CouponItem(0L, num, name, id2, availableShop, description, notes, str, couponItemSpa2.getEndTime(), couponItemSpa2.getEnvironments(), new CouponImageItem(couponItemSpa2.getImageUrl(), null, null), null, null, null, Boolean.FALSE, couponItemSpa2.getRedeemedFlag(), null, couponItemSpa2.getMemberCouponId(), 79873, null), pair.f21785b));
                }
                sVar.f38124b.c(arrayList2, true);
            }
        }
    }
}
