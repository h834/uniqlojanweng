package com.fastretailing.data.collection.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionStoreImage.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionStoreImage {

    @b("height")
    private final int height;

    @b("url")
    private final String url;

    @b("width")
    private final int width;

    public CollectionStoreImage(String str, int i10, int i11) {
        this.url = str;
        this.width = i10;
        this.height = i11;
    }

    public static /* synthetic */ CollectionStoreImage copy$default(CollectionStoreImage collectionStoreImage, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = collectionStoreImage.url;
        }
        if ((i12 & 2) != 0) {
            i10 = collectionStoreImage.width;
        }
        if ((i12 & 4) != 0) {
            i11 = collectionStoreImage.height;
        }
        return collectionStoreImage.copy(str, i10, i11);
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
    public final CollectionStoreImage copy(String str, int i10, int i11) {
        return new CollectionStoreImage(str, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionStoreImage)) {
            return false;
        }
        CollectionStoreImage collectionStoreImage = (CollectionStoreImage) obj;
        if (Intrinsics.a(this.url, collectionStoreImage.url) && this.width == collectionStoreImage.width && this.height == collectionStoreImage.height) {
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
        StringBuilder sb2 = new StringBuilder("CollectionStoreImage(url=");
        sb2.append(this.url);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", height=");
        return androidx.activity.b.g(sb2, this.height, ')');
    }
}
