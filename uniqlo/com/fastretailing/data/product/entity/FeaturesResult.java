package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordSuggestionResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class FeaturesResult {

    @b("image")
    private final String image;

    @b("title")
    private final String title;

    @b("url")
    private final String url;

    public FeaturesResult(String str, String str2, String str3) {
        this.title = str;
        this.url = str2;
        this.image = str3;
    }

    public static /* synthetic */ FeaturesResult copy$default(FeaturesResult featuresResult, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = featuresResult.title;
        }
        if ((i10 & 2) != 0) {
            str2 = featuresResult.url;
        }
        if ((i10 & 4) != 0) {
            str3 = featuresResult.image;
        }
        return featuresResult.copy(str, str2, str3);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.image;
    }

    @NotNull
    public final FeaturesResult copy(String str, String str2, String str3) {
        return new FeaturesResult(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeaturesResult)) {
            return false;
        }
        FeaturesResult featuresResult = (FeaturesResult) obj;
        if (Intrinsics.a(this.title, featuresResult.title) && Intrinsics.a(this.url, featuresResult.url) && Intrinsics.a(this.image, featuresResult.image)) {
            return true;
        }
        return false;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.title;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.url;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.image;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FeaturesResult(title=");
        sb2.append(this.title);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", image=");
        return androidx.activity.b.h(sb2, this.image, ')');
    }
}
