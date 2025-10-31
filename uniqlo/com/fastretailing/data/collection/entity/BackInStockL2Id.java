package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackInStockL2Id.kt */
@Metadata
/* loaded from: classes.dex */
public final class BackInStockL2Id {

    @b("l2Id")
    @NotNull
    private final String l2Id;

    public BackInStockL2Id(@NotNull String l2Id) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        this.l2Id = l2Id;
    }

    public static /* synthetic */ BackInStockL2Id copy$default(BackInStockL2Id backInStockL2Id, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = backInStockL2Id.l2Id;
        }
        return backInStockL2Id.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.l2Id;
    }

    @NotNull
    public final BackInStockL2Id copy(@NotNull String l2Id) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        return new BackInStockL2Id(l2Id);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof BackInStockL2Id) && Intrinsics.a(this.l2Id, ((BackInStockL2Id) obj).l2Id)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getL2Id() {
        return this.l2Id;
    }

    public int hashCode() {
        return this.l2Id.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("BackInStockL2Id(l2Id="), this.l2Id, ')');
    }
}
