package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsUnsupportedItem extends CmsItem {

    @b("_type")
    private final String _type;

    public CmsUnsupportedItem(String str) {
        super(LayoutType.NONE);
        this._type = str;
    }

    public static /* synthetic */ CmsUnsupportedItem copy$default(CmsUnsupportedItem cmsUnsupportedItem, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsUnsupportedItem._type;
        }
        return cmsUnsupportedItem.copy(str);
    }

    public final String component1() {
        return this._type;
    }

    @NotNull
    public final CmsUnsupportedItem copy(String str) {
        return new CmsUnsupportedItem(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CmsUnsupportedItem) && Intrinsics.a(this._type, ((CmsUnsupportedItem) obj)._type)) {
            return true;
        }
        return false;
    }

    public final String get_type() {
        return this._type;
    }

    public int hashCode() {
        String str = this._type;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("CmsUnsupportedItem(_type="), this._type, ')');
    }
}
