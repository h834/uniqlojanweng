package jk;

import com.facebook.stetho.websocket.CloseCodes;
import com.fastretailing.data.coupon.entity.CouponEnvironment;
import com.fastretailing.data.coupon.entity.CouponImageItem;
import com.fastretailing.data.coupon.entity.CouponItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kk.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: CouponListMapperV1.kt */
/* loaded from: classes2.dex */
public final class d implements w7.x<kk.a, List<? extends CouponItem>> {
    @Override // w7.x
    public final kk.a a(List<? extends CouponItem> list) {
        String str;
        String str2;
        String str3;
        Date date;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z10;
        boolean z11;
        a.EnumC0273a enumC0273a;
        List<? extends CouponItem> entity = list;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<? extends CouponItem> list2 = entity;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        for (CouponItem couponItem : list2) {
            String couponId = couponItem.getCouponId();
            if (couponId == null) {
                str = "";
            } else {
                str = couponId;
            }
            String memberCouponId = couponItem.getMemberCouponId();
            if (memberCouponId == null) {
                str2 = "";
            } else {
                str2 = memberCouponId;
            }
            String name = couponItem.getName();
            if (name == null) {
                str3 = "";
            } else {
                str3 = name;
            }
            Long endTime = couponItem.getEndTime();
            if (endTime != null) {
                date = new Date(CloseCodes.NORMAL_CLOSURE * endTime.longValue());
            } else {
                date = null;
            }
            String commentAvailableStores = couponItem.getCommentAvailableStores();
            if (commentAvailableStores == null) {
                str4 = "";
            } else {
                str4 = commentAvailableStores;
            }
            String commentCaution = couponItem.getCommentCaution();
            if (commentCaution == null) {
                str5 = "";
            } else {
                str5 = commentCaution;
            }
            String commentDetailedDescription = couponItem.getCommentDetailedDescription();
            if (commentDetailedDescription == null) {
                str6 = "";
            } else {
                str6 = commentDetailedDescription;
            }
            CouponImageItem image = couponItem.getImage();
            if (image != null) {
                str7 = image.getUrl();
            } else {
                str7 = null;
            }
            List<CouponEnvironment> environments = couponItem.getEnvironments();
            if (environments == null) {
                environments = b0.f39229a;
            }
            ArrayList arrayList2 = new ArrayList();
            for (CouponEnvironment couponEnvironment : environments) {
                a.EnumC0273a.C0274a c0274a = a.EnumC0273a.Companion;
                String value = couponEnvironment.getValue();
                c0274a.getClass();
                Intrinsics.checkNotNullParameter(value, "value");
                if (Intrinsics.a(value, "store")) {
                    enumC0273a = a.EnumC0273a.STORE;
                } else if (Intrinsics.a(value, "ec")) {
                    enumC0273a = a.EnumC0273a.EC;
                } else {
                    enumC0273a = null;
                }
                if (enumC0273a != null) {
                    arrayList2.add(enumC0273a);
                }
            }
            Boolean used = couponItem.getUsed();
            if (used != null) {
                z10 = used.booleanValue();
            } else {
                z10 = false;
            }
            Boolean read = couponItem.getRead();
            if (read != null) {
                z11 = read.booleanValue();
            } else {
                z11 = false;
            }
            arrayList.add(new a.b(str, str2, str3, date, str4, str5, str6, str7, arrayList2, z10, z11));
        }
        return new kk.a("", arrayList);
    }

    @Override // w7.x
    @NotNull
    public final List<kk.a> b(@NotNull List<? extends List<? extends CouponItem>> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        throw a0.a.p((List) aVar, "entity", "The operation is not supported.");
    }
}
