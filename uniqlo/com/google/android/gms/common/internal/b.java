package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class b {
    @NonNull
    public static ApiException a(@NonNull Status status) {
        boolean z10;
        if (status.f8492c != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return new ResolvableApiException(status);
        }
        return new ApiException(status);
    }
}
