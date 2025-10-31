package com.fastretailing.data.product.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsPromotionalMessagePosition.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsPromotionalMessagePosition {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CmsPromotionalMessagePosition[] $VALUES;

    @b("CartMessage")
    public static final CmsPromotionalMessagePosition CART_MESSAGE = new CmsPromotionalMessagePosition("CART_MESSAGE", 0);

    @b("IMark")
    public static final CmsPromotionalMessagePosition IMARK = new CmsPromotionalMessagePosition("IMARK", 1);

    @b("Modal")
    public static final CmsPromotionalMessagePosition MODAL = new CmsPromotionalMessagePosition("MODAL", 2);

    private static final /* synthetic */ CmsPromotionalMessagePosition[] $values() {
        return new CmsPromotionalMessagePosition[]{CART_MESSAGE, IMARK, MODAL};
    }

    static {
        CmsPromotionalMessagePosition[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CmsPromotionalMessagePosition(String str, int i10) {
    }

    @NotNull
    public static a<CmsPromotionalMessagePosition> getEntries() {
        return $ENTRIES;
    }

    public static CmsPromotionalMessagePosition valueOf(String str) {
        return (CmsPromotionalMessagePosition) Enum.valueOf(CmsPromotionalMessagePosition.class, str);
    }

    public static CmsPromotionalMessagePosition[] values() {
        return (CmsPromotionalMessagePosition[]) $VALUES.clone();
    }
}
