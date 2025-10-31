package com.fastretailing.data.cms.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsDestinationType.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsDestinationType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CmsDestinationType[] $VALUES;

    @b("app")
    public static final CmsDestinationType APP = new CmsDestinationType("APP", 0);

    @b("web")
    public static final CmsDestinationType WEB = new CmsDestinationType("WEB", 1);

    @b("search")
    public static final CmsDestinationType SEARCH = new CmsDestinationType("SEARCH", 2);

    @b("product")
    public static final CmsDestinationType PRODUCT = new CmsDestinationType("PRODUCT", 3);

    private static final /* synthetic */ CmsDestinationType[] $values() {
        return new CmsDestinationType[]{APP, WEB, SEARCH, PRODUCT};
    }

    static {
        CmsDestinationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CmsDestinationType(String str, int i10) {
    }

    @NotNull
    public static a<CmsDestinationType> getEntries() {
        return $ENTRIES;
    }

    public static CmsDestinationType valueOf(String str) {
        return (CmsDestinationType) Enum.valueOf(CmsDestinationType.class, str);
    }

    public static CmsDestinationType[] values() {
        return (CmsDestinationType[]) $VALUES.clone();
    }
}
