package com.google.android.recaptcha.internal;

import java.util.TimerTask;
import ws.g0;
import ws.h;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdh extends TimerTask {
    final /* synthetic */ zzdk zza;

    public zzdh(zzdk zzdkVar) {
        this.zza = zzdkVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        g0 g0Var;
        zzdk zzdkVar = this.zza;
        g0Var = zzdkVar.zzd;
        h.c(g0Var, null, new zzdi(zzdkVar, null), 3);
    }
}
