package com.fastretailing.data.cms.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsV2 {

    @b("result")
    private final CmsResultV2 result;

    @b("status")
    private final String status;

    public CmsV2(String str, CmsResultV2 cmsResultV2) {
        this.status = str;
        this.result = cmsResultV2;
    }

    public static /* synthetic */ CmsV2 copy$default(CmsV2 cmsV2, String str, CmsResultV2 cmsResultV2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsV2.status;
        }
        if ((i10 & 2) != 0) {
            cmsResultV2 = cmsV2.result;
        }
        return cmsV2.copy(str, cmsResultV2);
    }

    public final String component1() {
        return this.status;
    }

    public final CmsResultV2 component2() {
        return this.result;
    }

    @NotNull
    public final CmsV2 copy(String str, CmsResultV2 cmsResultV2) {
        return new CmsV2(str, cmsResultV2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsV2)) {
            return false;
        }
        CmsV2 cmsV2 = (CmsV2) obj;
        if (Intrinsics.a(this.status, cmsV2.status) && Intrinsics.a(this.result, cmsV2.result)) {
            return true;
        }
        return false;
    }

    public final CmsResultV2 getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        CmsResultV2 cmsResultV2 = this.result;
        if (cmsResultV2 != null) {
            i10 = cmsResultV2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "CmsV2(status=" + this.status + ", result=" + this.result + ')';
    }
}
