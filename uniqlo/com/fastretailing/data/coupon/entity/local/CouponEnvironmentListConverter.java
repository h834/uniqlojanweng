package com.fastretailing.data.coupon.entity.local;

import com.fastretailing.data.coupon.entity.CouponEnvironment;
import io.objectbox.converter.PropertyConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.r;
import zr.z;

/* compiled from: CouponEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponEnvironmentListConverter implements PropertyConverter<List<? extends CouponEnvironment>, String> {
    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(List<? extends CouponEnvironment> list) {
        if (list != null) {
            return z.z(list, ",", null, null, null, 62);
        }
        return null;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public List<CouponEnvironment> convertToEntityProperty(String str) {
        List L;
        if (str == null || (L = r.L(str, new String[]{","})) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = L.iterator();
        while (it.hasNext()) {
            CouponEnvironment of2 = CouponEnvironment.Companion.of((String) it.next());
            if (of2 != null) {
                arrayList.add(of2);
            }
        }
        return arrayList;
    }
}
