package com.google.android.gms.internal.p002firebaseauthapi;

import a0.f;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import ib.a;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaex extends zzade {
    private final String zza;
    private final /* synthetic */ zzaew zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaex(zzaew zzaewVar, zzade zzadeVar, String str) {
        super(zzadeVar);
        this.zzb = zzaewVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzade
    public final void zza(Status status) {
        a aVar;
        HashMap hashMap;
        aVar = zzaew.zza;
        StringBuilder o10 = f.o("SMS verification code request failed: ", b.a(status.f8490a), " ");
        o10.append(status.f8491b);
        aVar.c(o10.toString(), new Object[0]);
        hashMap = this.zzb.zzd;
        zzaez zzaezVar = (zzaez) hashMap.get(this.zza);
        if (zzaezVar == null) {
            return;
        }
        Iterator<zzade> it = zzaezVar.zzb.iterator();
        while (it.hasNext()) {
            it.next().zza(status);
        }
        this.zzb.zzc(this.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzade
    public final void zzb(String str) {
        a aVar;
        HashMap hashMap;
        aVar = zzaew.zza;
        aVar.a("onCodeSent", new Object[0]);
        hashMap = this.zzb.zzd;
        zzaez zzaezVar = (zzaez) hashMap.get(this.zza);
        if (zzaezVar == null) {
            return;
        }
        Iterator<zzade> it = zzaezVar.zzb.iterator();
        while (it.hasNext()) {
            it.next().zzb(str);
        }
        zzaezVar.zzg = true;
        zzaezVar.zzd = str;
        if (zzaezVar.zza <= 0) {
            this.zzb.zzb(this.zza);
        } else if (!zzaezVar.zzc) {
            this.zzb.zze(this.zza);
        } else if (!zzag.zzc(zzaezVar.zze)) {
            zzaew.zza(this.zzb, this.zza);
        }
    }
}
