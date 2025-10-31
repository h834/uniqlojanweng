package com.appsflyer;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: classes.dex */
public enum AFPurchaseType {
    SUBSCRIPTION("subscription"),
    ONE_TIME_PURCHASE("one_time_purchase");


    @NotNull
    private final String AFInAppEventParameterName;

    AFPurchaseType(String str) {
        this.AFInAppEventParameterName = str;
    }

    @NotNull
    public final String getValue() {
        return this.AFInAppEventParameterName;
    }
}
