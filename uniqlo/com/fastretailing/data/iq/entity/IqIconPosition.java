package com.fastretailing.data.iq.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqConfig.kt */
@Metadata
/* loaded from: classes.dex */
public final class IqIconPosition {

    @b("bottom")
    private final float bottom;

    @b("left")
    private final float left;

    @b("right")
    private final float right;

    @b("top")
    private final float top;

    public IqIconPosition(float f10, float f11, float f12, float f13) {
        this.left = f10;
        this.right = f11;
        this.top = f12;
        this.bottom = f13;
    }

    public static /* synthetic */ IqIconPosition copy$default(IqIconPosition iqIconPosition, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = iqIconPosition.left;
        }
        if ((i10 & 2) != 0) {
            f11 = iqIconPosition.right;
        }
        if ((i10 & 4) != 0) {
            f12 = iqIconPosition.top;
        }
        if ((i10 & 8) != 0) {
            f13 = iqIconPosition.bottom;
        }
        return iqIconPosition.copy(f10, f11, f12, f13);
    }

    public final float component1() {
        return this.left;
    }

    public final float component2() {
        return this.right;
    }

    public final float component3() {
        return this.top;
    }

    public final float component4() {
        return this.bottom;
    }

    @NotNull
    public final IqIconPosition copy(float f10, float f11, float f12, float f13) {
        return new IqIconPosition(f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IqIconPosition)) {
            return false;
        }
        IqIconPosition iqIconPosition = (IqIconPosition) obj;
        if (Float.compare(this.left, iqIconPosition.left) == 0 && Float.compare(this.right, iqIconPosition.right) == 0 && Float.compare(this.top, iqIconPosition.top) == 0 && Float.compare(this.bottom, iqIconPosition.bottom) == 0) {
            return true;
        }
        return false;
    }

    public final float getBottom() {
        return this.bottom;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getTop() {
        return this.top;
    }

    public int hashCode() {
        return Float.hashCode(this.bottom) + x.b(this.top, x.b(this.right, Float.hashCode(this.left) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return "IqIconPosition(left=" + this.left + ", right=" + this.right + ", top=" + this.top + ", bottom=" + this.bottom + ')';
    }
}
