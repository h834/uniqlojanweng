package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.GenericJsonConverter;
import com.fastretailing.data.product.entity.CmsPromotionalMessage;
import io.objectbox.converter.PropertyConverter;
import kotlin.Metadata;

/* compiled from: ProductEntityConverters.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsPromotionalMessageConverter implements PropertyConverter<CmsPromotionalMessage, String> {
    private final /* synthetic */ GenericJsonConverter<CmsPromotionalMessage> $$delegate_0 = new GenericJsonConverter<>(CmsPromotionalMessage.class);

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(CmsPromotionalMessage cmsPromotionalMessage) {
        return this.$$delegate_0.convertToDatabaseValue((GenericJsonConverter<CmsPromotionalMessage>) cmsPromotionalMessage);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public CmsPromotionalMessage convertToEntityProperty(String str) {
        return this.$$delegate_0.convertToEntityProperty(str);
    }
}
