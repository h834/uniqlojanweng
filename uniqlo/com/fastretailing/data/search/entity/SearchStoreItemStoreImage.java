package com.fastretailing.data.search.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchStoreItemStoreImage.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchStoreItemStoreImage {

    @b("height")
    private final int height;

    @b("url")
    private final String url;

    @b("width")
    private final int width;

    public SearchStoreItemStoreImage(String str, int i10, int i11) {
        this.url = str;
        this.width = i10;
        this.height = i11;
    }

    public static /* synthetic */ SearchStoreItemStoreImage copy$default(SearchStoreItemStoreImage searchStoreItemStoreImage, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = searchStoreItemStoreImage.url;
        }
        if ((i12 & 2) != 0) {
            i10 = searchStoreItemStoreImage.width;
        }
        if ((i12 & 4) != 0) {
            i11 = searchStoreItemStoreImage.height;
        }
        return searchStoreItemStoreImage.copy(str, i10, i11);
    }

    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.width;
    }

    public final int component3() {
        return this.height;
    }

    @NotNull
    public final SearchStoreItemStoreImage copy(String str, int i10, int i11) {
        return new SearchStoreItemStoreImage(str, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchStoreItemStoreImage)) {
            return false;
        }
        SearchStoreItemStoreImage searchStoreItemStoreImage = (SearchStoreItemStoreImage) obj;
        if (Intrinsics.a(this.url, searchStoreItemStoreImage.url) && this.width == searchStoreItemStoreImage.width && this.height == searchStoreItemStoreImage.height) {
            return true;
        }
        return false;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int hashCode;
        String str = this.url;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Integer.hashCode(this.height) + x.c(this.width, hashCode * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchStoreItemStoreImage(url=");
        sb2.append(this.url);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", height=");
        return androidx.activity.b.g(sb2, this.height, ')');
    }
}
