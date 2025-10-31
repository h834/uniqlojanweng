package com.fastretailing.data.product.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DisplayFlag.kt */
@Metadata
/* loaded from: classes.dex */
public final class DisplayFlag {

    @b("showFlag")
    private final boolean showFlag;

    public DisplayFlag(boolean z10) {
        this.showFlag = z10;
    }

    public static /* synthetic */ DisplayFlag copy$default(DisplayFlag displayFlag, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = displayFlag.showFlag;
        }
        return displayFlag.copy(z10);
    }

    public final boolean component1() {
        return this.showFlag;
    }

    @NotNull
    public final DisplayFlag copy(boolean z10) {
        return new DisplayFlag(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof DisplayFlag) && this.showFlag == ((DisplayFlag) obj).showFlag) {
            return true;
        }
        return false;
    }

    public final boolean getShowFlag() {
        return this.showFlag;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showFlag);
    }

    @NotNull
    public String toString() {
        return f.l(new StringBuilder("DisplayFlag(showFlag="), this.showFlag, ')');
    }
}
