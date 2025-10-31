package com.fastretailing.data.iq.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqConfig.kt */
@Metadata
/* loaded from: classes.dex */
public final class Icon {

    @b("iconImage")
    private final String iconImage;

    @b("position")
    @NotNull
    private final IqIconPosition position;

    @b("show")
    private final boolean show;

    @b("timeToShowIcon")
    private final int timeToShowIcon;

    public Icon(boolean z10, int i10, String str, @NotNull IqIconPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.show = z10;
        this.timeToShowIcon = i10;
        this.iconImage = str;
        this.position = position;
    }

    public static /* synthetic */ Icon copy$default(Icon icon, boolean z10, int i10, String str, IqIconPosition iqIconPosition, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = icon.show;
        }
        if ((i11 & 2) != 0) {
            i10 = icon.timeToShowIcon;
        }
        if ((i11 & 4) != 0) {
            str = icon.iconImage;
        }
        if ((i11 & 8) != 0) {
            iqIconPosition = icon.position;
        }
        return icon.copy(z10, i10, str, iqIconPosition);
    }

    public final boolean component1() {
        return this.show;
    }

    public final int component2() {
        return this.timeToShowIcon;
    }

    public final String component3() {
        return this.iconImage;
    }

    @NotNull
    public final IqIconPosition component4() {
        return this.position;
    }

    @NotNull
    public final Icon copy(boolean z10, int i10, String str, @NotNull IqIconPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return new Icon(z10, i10, str, position);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Icon)) {
            return false;
        }
        Icon icon = (Icon) obj;
        if (this.show == icon.show && this.timeToShowIcon == icon.timeToShowIcon && Intrinsics.a(this.iconImage, icon.iconImage) && Intrinsics.a(this.position, icon.position)) {
            return true;
        }
        return false;
    }

    public final String getIconImage() {
        return this.iconImage;
    }

    @NotNull
    public final IqIconPosition getPosition() {
        return this.position;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final int getTimeToShowIcon() {
        return this.timeToShowIcon;
    }

    public int hashCode() {
        int hashCode;
        int c10 = x.c(this.timeToShowIcon, Boolean.hashCode(this.show) * 31, 31);
        String str = this.iconImage;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.position.hashCode() + ((c10 + hashCode) * 31);
    }

    @NotNull
    public String toString() {
        return "Icon(show=" + this.show + ", timeToShowIcon=" + this.timeToShowIcon + ", iconImage=" + this.iconImage + ", position=" + this.position + ')';
    }
}
