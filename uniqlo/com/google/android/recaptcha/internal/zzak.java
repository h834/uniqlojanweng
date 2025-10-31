package com.google.android.recaptcha.internal;

import java.util.TimerTask;
import ws.g0;
import ws.h;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzak extends TimerTask {
    final /* synthetic */ zzap zza;

    public zzak(zzap zzapVar) {
        this.zza = zzapVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        g0 g0Var;
        zzap zzapVar = this.zza;
        g0Var = zzapVar.zzb;
        h.c(g0Var, null, new zzal(zzapVar, null), 3);
    }
}
