package com.fastretailing.data.store.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreImages.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreImages {

    @b("height")
    private final int height;

    @b("url")
    private final String url;

    @b("width")
    private final int width;

    public StoreImages(String str, int i10, int i11) {
        this.url = str;
        this.width = i10;
        this.height = i11;
    }

    public static /* synthetic */ StoreImages copy$default(StoreImages storeImages, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = storeImages.url;
        }
        if ((i12 & 2) != 0) {
            i10 = storeImages.width;
        }
        if ((i12 & 4) != 0) {
            i11 = storeImages.height;
        }
        return storeImages.copy(str, i10, i11);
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
    public final StoreImages copy(String str, int i10, int i11) {
        return new StoreImages(str, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreImages)) {
            return false;
        }
        StoreImages storeImages = (StoreImages) obj;
        if (Intrinsics.a(this.url, storeImages.url) && this.width == storeImages.width && this.height == storeImages.height) {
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
        StringBuilder sb2 = new StringBuilder("StoreImages(url=");
        sb2.append(this.url);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", height=");
        return androidx.activity.b.g(sb2, this.height, ')');
    }
}
