package hk;

import com.facebook.stetho.websocket.CloseCodes;
import com.fastretailing.data.coupon.entity.CouponItemSpa;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.o;
import zr.q;

/* compiled from: CouponDetailMapperV2.kt */
/* loaded from: classes2.dex */
public final class b implements x<ik.a, CouponItemSpa> {
    @NotNull
    public static ik.a d(@NotNull CouponItemSpa entity) {
        String str;
        Date date;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(entity, "entity");
        String id2 = entity.getId();
        String name = entity.getName();
        if (name == null) {
            str = "";
        } else {
            str = name;
        }
        Long endTime = entity.getEndTime();
        if (endTime != null) {
            date = new Date(CloseCodes.NORMAL_CLOSURE * endTime.longValue());
        } else {
            date = null;
        }
        Date date2 = date;
        String availableShop = entity.getAvailableShop();
        if (availableShop == null) {
            str2 = "";
        } else {
            str2 = availableShop;
        }
        String notes = entity.getNotes();
        if (notes == null) {
            str3 = "";
        } else {
            str3 = notes;
        }
        String description = entity.getDescription();
        if (description == null) {
            str4 = "";
        } else {
            str4 = description;
        }
        return new ik.a(id2, str, date2, str2, str3, str4, entity.getImageUrl());
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ ik.a a(CouponItemSpa couponItemSpa) {
        return d(couponItemSpa);
    }

    @Override // w7.x
    @NotNull
    public final List<ik.a> b(@NotNull List<? extends CouponItemSpa> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends CouponItemSpa> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((CouponItemSpa) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CouponItemSpa entity = (CouponItemSpa) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(d(entity));
    }
}
