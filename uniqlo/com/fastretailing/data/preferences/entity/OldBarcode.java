package com.fastretailing.data.preferences.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OldBarcode.kt */
@Metadata
/* loaded from: classes.dex */
public final class OldBarcode {

    @b("mDate")
    private final long date;

    @b("mPlu")
    @NotNull
    private final String plu;

    public OldBarcode(@NotNull String plu, long j10) {
        Intrinsics.checkNotNullParameter(plu, "plu");
        this.plu = plu;
        this.date = j10;
    }

    public final long getDate() {
        return this.date;
    }

    @NotNull
    public final String getPlu() {
        return this.plu;
    }
}
