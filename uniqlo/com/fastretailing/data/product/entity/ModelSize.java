package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModelSize.kt */
@Metadata
/* loaded from: classes.dex */
public final class ModelSize {

    @b("bustSize")
    private final String bustSize;

    @b("height")
    private final String height;

    @b("hipSize")
    private final String hipSize;

    @b("waistSize")
    private final String waistSize;

    public ModelSize(String str, String str2, String str3, String str4) {
        this.height = str;
        this.bustSize = str2;
        this.waistSize = str3;
        this.hipSize = str4;
    }

    public static /* synthetic */ ModelSize copy$default(ModelSize modelSize, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = modelSize.height;
        }
        if ((i10 & 2) != 0) {
            str2 = modelSize.bustSize;
        }
        if ((i10 & 4) != 0) {
            str3 = modelSize.waistSize;
        }
        if ((i10 & 8) != 0) {
            str4 = modelSize.hipSize;
        }
        return modelSize.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.height;
    }

    public final String component2() {
        return this.bustSize;
    }

    public final String component3() {
        return this.waistSize;
    }

    public final String component4() {
        return this.hipSize;
    }

    @NotNull
    public final ModelSize copy(String str, String str2, String str3, String str4) {
        return new ModelSize(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModelSize)) {
            return false;
        }
        ModelSize modelSize = (ModelSize) obj;
        if (Intrinsics.a(this.height, modelSize.height) && Intrinsics.a(this.bustSize, modelSize.bustSize) && Intrinsics.a(this.waistSize, modelSize.waistSize) && Intrinsics.a(this.hipSize, modelSize.hipSize)) {
            return true;
        }
        return false;
    }

    public final String getBustSize() {
        return this.bustSize;
    }

    public final String getHeight() {
        return this.height;
    }

    public final String getHipSize() {
        return this.hipSize;
    }

    public final String getWaistSize() {
        return this.waistSize;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.height;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.bustSize;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.waistSize;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.hipSize;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ModelSize(height=");
        sb2.append(this.height);
        sb2.append(", bustSize=");
        sb2.append(this.bustSize);
        sb2.append(", waistSize=");
        sb2.append(this.waistSize);
        sb2.append(", hipSize=");
        return androidx.activity.b.h(sb2, this.hipSize, ')');
    }
}
