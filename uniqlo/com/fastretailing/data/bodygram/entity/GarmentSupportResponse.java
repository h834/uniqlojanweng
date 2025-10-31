package com.fastretailing.data.bodygram.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GarmentSupportResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class GarmentSupportResponse {

    @b("support")
    private final GarmentSupport support;

    public GarmentSupportResponse(GarmentSupport garmentSupport) {
        this.support = garmentSupport;
    }

    public static /* synthetic */ GarmentSupportResponse copy$default(GarmentSupportResponse garmentSupportResponse, GarmentSupport garmentSupport, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            garmentSupport = garmentSupportResponse.support;
        }
        return garmentSupportResponse.copy(garmentSupport);
    }

    public final GarmentSupport component1() {
        return this.support;
    }

    @NotNull
    public final GarmentSupportResponse copy(GarmentSupport garmentSupport) {
        return new GarmentSupportResponse(garmentSupport);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof GarmentSupportResponse) && Intrinsics.a(this.support, ((GarmentSupportResponse) obj).support)) {
            return true;
        }
        return false;
    }

    public final GarmentSupport getSupport() {
        return this.support;
    }

    public int hashCode() {
        GarmentSupport garmentSupport = this.support;
        if (garmentSupport == null) {
            return 0;
        }
        return garmentSupport.hashCode();
    }

    @NotNull
    public String toString() {
        return "GarmentSupportResponse(support=" + this.support + ')';
    }
}
