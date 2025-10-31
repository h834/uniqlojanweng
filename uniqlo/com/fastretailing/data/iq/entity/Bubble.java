package com.fastretailing.data.iq.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqConfig.kt */
@Metadata
/* loaded from: classes.dex */
public final class Bubble {

    @b("bubbleText")
    @NotNull
    private final String bubbleText;

    @b("show")
    private final boolean show;

    @b("timeToShowIcon")
    private final int timeToShowIcon;

    public Bubble(boolean z10, int i10, @NotNull String bubbleText) {
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        this.show = z10;
        this.timeToShowIcon = i10;
        this.bubbleText = bubbleText;
    }

    public static /* synthetic */ Bubble copy$default(Bubble bubble, boolean z10, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = bubble.show;
        }
        if ((i11 & 2) != 0) {
            i10 = bubble.timeToShowIcon;
        }
        if ((i11 & 4) != 0) {
            str = bubble.bubbleText;
        }
        return bubble.copy(z10, i10, str);
    }

    public final boolean component1() {
        return this.show;
    }

    public final int component2() {
        return this.timeToShowIcon;
    }

    @NotNull
    public final String component3() {
        return this.bubbleText;
    }

    @NotNull
    public final Bubble copy(boolean z10, int i10, @NotNull String bubbleText) {
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        return new Bubble(z10, i10, bubbleText);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bubble)) {
            return false;
        }
        Bubble bubble = (Bubble) obj;
        if (this.show == bubble.show && this.timeToShowIcon == bubble.timeToShowIcon && Intrinsics.a(this.bubbleText, bubble.bubbleText)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBubbleText() {
        return this.bubbleText;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final int getTimeToShowIcon() {
        return this.timeToShowIcon;
    }

    public int hashCode() {
        return this.bubbleText.hashCode() + x.c(this.timeToShowIcon, Boolean.hashCode(this.show) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Bubble(show=");
        sb2.append(this.show);
        sb2.append(", timeToShowIcon=");
        sb2.append(this.timeToShowIcon);
        sb2.append(", bubbleText=");
        return androidx.activity.b.h(sb2, this.bubbleText, ')');
    }
}
