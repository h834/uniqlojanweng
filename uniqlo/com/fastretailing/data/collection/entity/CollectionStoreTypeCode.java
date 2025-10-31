package com.fastretailing.data.collection.entity;

import com.facebook.stetho.websocket.CloseCodes;
import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CollectionStoreTypeCode.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionStoreTypeCode {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CollectionStoreTypeCode[] $VALUES;
    private final int value;

    @b("1000")
    public static final CollectionStoreTypeCode NORMAL = new CollectionStoreTypeCode("NORMAL", 0, CloseCodes.NORMAL_CLOSURE);

    @b("1001")
    public static final CollectionStoreTypeCode LARGE_STORE = new CollectionStoreTypeCode("LARGE_STORE", 1, 1001);

    @b("1005")
    public static final CollectionStoreTypeCode FLAGSHIP_STORE = new CollectionStoreTypeCode("FLAGSHIP_STORE", 2, 1005);

    private static final /* synthetic */ CollectionStoreTypeCode[] $values() {
        return new CollectionStoreTypeCode[]{NORMAL, LARGE_STORE, FLAGSHIP_STORE};
    }

    static {
        CollectionStoreTypeCode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CollectionStoreTypeCode(String str, int i10, int i11) {
        this.value = i11;
    }

    @NotNull
    public static a<CollectionStoreTypeCode> getEntries() {
        return $ENTRIES;
    }

    public static CollectionStoreTypeCode valueOf(String str) {
        return (CollectionStoreTypeCode) Enum.valueOf(CollectionStoreTypeCode.class, str);
    }

    public static CollectionStoreTypeCode[] values() {
        return (CollectionStoreTypeCode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
