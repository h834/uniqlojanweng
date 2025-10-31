package com.fastretailing.data.search.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchRecommendedStore.kt */
@Metadata
/* loaded from: classes.dex */
public final class BusinessStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ BusinessStatus[] $VALUES;

    @NotNull
    public static final Companion Companion;

    @NotNull
    private final String value;
    public static final BusinessStatus OPEN = new BusinessStatus("OPEN", 0, "OPEN");
    public static final BusinessStatus SUSPENDED = new BusinessStatus("SUSPENDED", 1, "SUSPENDED");
    public static final BusinessStatus DISCONTINUED = new BusinessStatus("DISCONTINUED", 2, "DISCONTINUED");
    public static final BusinessStatus COMING_SOON = new BusinessStatus("COMING_SOON", 3, "COMING_SOON");
    public static final BusinessStatus UNDEFINED = new BusinessStatus("UNDEFINED", 4, "");

    /* compiled from: SearchRecommendedStore.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BusinessStatus fromValue(String str) {
            BusinessStatus businessStatus;
            BusinessStatus[] values = BusinessStatus.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    businessStatus = values[i10];
                    if (Intrinsics.a(businessStatus.getValue(), str)) {
                        break;
                    }
                    i10++;
                } else {
                    businessStatus = null;
                    break;
                }
            }
            if (businessStatus == null) {
                return BusinessStatus.UNDEFINED;
            }
            return businessStatus;
        }
    }

    private static final /* synthetic */ BusinessStatus[] $values() {
        return new BusinessStatus[]{OPEN, SUSPENDED, DISCONTINUED, COMING_SOON, UNDEFINED};
    }

    static {
        BusinessStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
        Companion = new Companion(null);
    }

    private BusinessStatus(String str, int i10, String str2) {
        this.value = str2;
    }

    @NotNull
    public static a<BusinessStatus> getEntries() {
        return $ENTRIES;
    }

    public static BusinessStatus valueOf(String str) {
        return (BusinessStatus) Enum.valueOf(BusinessStatus.class, str);
    }

    public static BusinessStatus[] values() {
        return (BusinessStatus[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
