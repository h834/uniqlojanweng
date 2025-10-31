package com.fastretailing.data.cms.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsDataType.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsDataType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CmsDataType[] $VALUES;

    @b("styleIds")
    public static final CmsDataType STYLE_IDS = new CmsDataType("STYLE_IDS", 0);

    @b("productIdsPlusColor")
    public static final CmsDataType PRODUCT_IDS_PLUS_COLOR = new CmsDataType("PRODUCT_IDS_PLUS_COLOR", 1);

    @b("hashTag")
    public static final CmsDataType HASH_TAG = new CmsDataType("HASH_TAG", 2);

    private static final /* synthetic */ CmsDataType[] $values() {
        return new CmsDataType[]{STYLE_IDS, PRODUCT_IDS_PLUS_COLOR, HASH_TAG};
    }

    static {
        CmsDataType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CmsDataType(String str, int i10) {
    }

    @NotNull
    public static a<CmsDataType> getEntries() {
        return $ENTRIES;
    }

    public static CmsDataType valueOf(String str) {
        return (CmsDataType) Enum.valueOf(CmsDataType.class, str);
    }

    public static CmsDataType[] values() {
        return (CmsDataType[]) $VALUES.clone();
    }
}
