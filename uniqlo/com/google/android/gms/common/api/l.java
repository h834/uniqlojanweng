package com.google.android.gms.common.api;

import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class l<R extends g> extends BasePendingResult<R> {

    /* renamed from: a, reason: collision with root package name */
    public final g f8671a;

    public l(Status status) {
        super((d) null);
        this.f8671a = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final R createFailedResult(Status status) {
        return (R) this.f8671a;
    }
}
