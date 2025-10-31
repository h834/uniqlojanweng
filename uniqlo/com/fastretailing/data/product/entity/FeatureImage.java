package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeatureImage.kt */
@Metadata
/* loaded from: classes.dex */
public final class FeatureImage {

    @b("text")
    private final String text;

    @b("imageUrl")
    private String url;

    public FeatureImage(String str, String str2) {
        this.text = str;
        this.url = str2;
    }

    public static /* synthetic */ FeatureImage copy$default(FeatureImage featureImage, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = featureImage.text;
        }
        if ((i10 & 2) != 0) {
            str2 = featureImage.url;
        }
        return featureImage.copy(str, str2);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.url;
    }

    @NotNull
    public final FeatureImage copy(String str, String str2) {
        return new FeatureImage(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureImage)) {
            return false;
        }
        FeatureImage featureImage = (FeatureImage) obj;
        if (Intrinsics.a(this.text, featureImage.text) && Intrinsics.a(this.url, featureImage.url)) {
            return true;
        }
        return false;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode;
        String str = this.text;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.url;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FeatureImage(text=");
        sb2.append(this.text);
        sb2.append(", url=");
        return androidx.activity.b.h(sb2, this.url, ')');
    }
}
