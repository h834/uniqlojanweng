package com.fastretailing.data.cms.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Cms.kt */
@Metadata
/* loaded from: classes.dex */
public final class Cms {

    @b("result")
    private final CmsResult result;

    @b("status")
    private final String status;

    public Cms(String str, CmsResult cmsResult) {
        this.status = str;
        this.result = cmsResult;
    }

    public static /* synthetic */ Cms copy$default(Cms cms, String str, CmsResult cmsResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cms.status;
        }
        if ((i10 & 2) != 0) {
            cmsResult = cms.result;
        }
        return cms.copy(str, cmsResult);
    }

    public final String component1() {
        return this.status;
    }

    public final CmsResult component2() {
        return this.result;
    }

    @NotNull
    public final Cms copy(String str, CmsResult cmsResult) {
        return new Cms(str, cmsResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cms)) {
            return false;
        }
        Cms cms = (Cms) obj;
        if (Intrinsics.a(this.status, cms.status) && Intrinsics.a(this.result, cms.result)) {
            return true;
        }
        return false;
    }

    public final CmsResult getResult() {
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
        CmsResult cmsResult = this.result;
        if (cmsResult != null) {
            i10 = cmsResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "Cms(status=" + this.status + ", result=" + this.result + ')';
    }
}
