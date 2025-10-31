package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.g;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
final class zzy extends g.a {
    private final d zza;

    public zzy(d dVar) {
        this.zza = dVar;
    }

    @Override // com.google.android.gms.common.api.internal.g
    public final void onResult(Status status) {
        this.zza.setResult(status);
    }
}
