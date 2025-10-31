package com.google.android.gms.internal.gtm;

import android.util.Log;
import sa.e;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzcu implements e {
    private int zza = 2;
    private boolean zzb;

    public final void error(Exception exc) {
    }

    @Override // sa.e
    public final int getLogLevel() {
        return this.zza;
    }

    public final void setLogLevel(int i10) {
        this.zza = i10;
        if (!this.zzb) {
            zzet<String> zzetVar = zzeu.zzc;
            String zzb = zzetVar.zzb();
            String zzb2 = zzetVar.zzb();
            StringBuilder sb2 = new StringBuilder(zzb2.length() + 91);
            sb2.append("Logger is deprecated. To enable debug logging, please run:\nadb shell setprop log.tag.");
            sb2.append(zzb2);
            sb2.append(" DEBUG");
            Log.i(zzb, sb2.toString());
            this.zzb = true;
        }
    }

    @Override // sa.e
    public final void error(String str) {
    }

    public final void info(String str) {
    }

    @Override // sa.e
    public final void verbose(String str) {
    }

    @Override // sa.e
    public final void warn(String str) {
    }
}
