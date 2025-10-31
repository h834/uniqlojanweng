package com.fastretailing.data.coupon.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.coupon.entity.CouponImageItem;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: CouponEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponImageItemConverter implements PropertyConverter<CouponImageItem, String> {
    private final /* synthetic */ GenericJsonConverter<CouponImageItem> $$delegate_0 = new GenericJsonConverter<>(CouponImageItem.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(CouponImageItem couponImageItem) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<CouponImageItem>) couponImageItem);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public CouponImageItem convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
