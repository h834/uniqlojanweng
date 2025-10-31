package com.fastretailing.data.cms.entity;

import com.fastretailing.data.common.entity.SPABFFResponse;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfo.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfo implements SPABFFResponse {

    @b("result")
    private final CmsInfoResult result;

    @b("status")
    private final String status;

    public CmsInfo(String str, CmsInfoResult cmsInfoResult) {
        this.status = str;
        this.result = cmsInfoResult;
    }

    public static /* synthetic */ CmsInfo copy$default(CmsInfo cmsInfo, String str, CmsInfoResult cmsInfoResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsInfo.status;
        }
        if ((i10 & 2) != 0) {
            cmsInfoResult = cmsInfo.result;
        }
        return cmsInfo.copy(str, cmsInfoResult);
    }

    public final String component1() {
        return this.status;
    }

    public final CmsInfoResult component2() {
        return this.result;
    }

    @NotNull
    public final CmsInfo copy(String str, CmsInfoResult cmsInfoResult) {
        return new CmsInfo(str, cmsInfoResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfo)) {
            return false;
        }
        CmsInfo cmsInfo = (CmsInfo) obj;
        if (Intrinsics.a(this.status, cmsInfo.status) && Intrinsics.a(this.result, cmsInfo.result)) {
            return true;
        }
        return false;
    }

    public final CmsInfoResult getResult() {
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
        CmsInfoResult cmsInfoResult = this.result;
        if (cmsInfoResult != null) {
            i10 = cmsInfoResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "CmsInfo(status=" + this.status + ", result=" + this.result + ')';
    }
}
