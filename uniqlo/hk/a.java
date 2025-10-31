package hk;

import com.facebook.stetho.websocket.CloseCodes;
import com.fastretailing.data.coupon.entity.Coupon;
import com.fastretailing.data.coupon.entity.CouponImageItem;
import com.fastretailing.data.coupon.entity.CouponItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.o;
import zr.q;

/* compiled from: CouponDetailMapperV1.kt */
/* loaded from: classes2.dex */
public final class a implements x<ik.a, Coupon> {
    @NotNull
    public static ik.a d(@NotNull Coupon entity) {
        String str;
        String str2;
        Date date;
        String str3;
        String str4;
        String str5;
        String str6;
        CouponImageItem image;
        String commentDetailedDescription;
        String commentCaution;
        String commentAvailableStores;
        Long endTime;
        String name;
        String couponId;
        Intrinsics.checkNotNullParameter(entity, "entity");
        CouponItem result = entity.getResult();
        if (result == null || (couponId = result.getCouponId()) == null) {
            str = "";
        } else {
            str = couponId;
        }
        CouponItem result2 = entity.getResult();
        if (result2 == null || (name = result2.getName()) == null) {
            str2 = "";
        } else {
            str2 = name;
        }
        CouponItem result3 = entity.getResult();
        if (result3 != null && (endTime = result3.getEndTime()) != null) {
            date = new Date(CloseCodes.NORMAL_CLOSURE * endTime.longValue());
        } else {
            date = null;
        }
        CouponItem result4 = entity.getResult();
        if (result4 == null || (commentAvailableStores = result4.getCommentAvailableStores()) == null) {
            str3 = "";
        } else {
            str3 = commentAvailableStores;
        }
        CouponItem result5 = entity.getResult();
        if (result5 == null || (commentCaution = result5.getCommentCaution()) == null) {
            str4 = "";
        } else {
            str4 = commentCaution;
        }
        CouponItem result6 = entity.getResult();
        if (result6 == null || (commentDetailedDescription = result6.getCommentDetailedDescription()) == null) {
            str5 = "";
        } else {
            str5 = commentDetailedDescription;
        }
        CouponItem result7 = entity.getResult();
        if (result7 != null && (image = result7.getImage()) != null) {
            str6 = image.getUrl();
        } else {
            str6 = null;
        }
        return new ik.a(str, str2, date, str3, str4, str5, str6);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ ik.a a(Coupon coupon) {
        return d(coupon);
    }

    @Override // w7.x
    @NotNull
    public final List<ik.a> b(@NotNull List<? extends Coupon> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends Coupon> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((Coupon) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Coupon entity = (Coupon) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(d(entity));
    }
}
