package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.gtm.zzfi;

/* compiled from: com.google.android.gms:play-services-analytics@@17.0.1 */
/* loaded from: classes.dex */
public final class AnalyticsReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public zzfi f8395a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull Context context, @NonNull Intent intent) {
        if (this.f8395a == null) {
            this.f8395a = new zzfi();
        }
        zzfi.zzb(context, intent);
    }
}
