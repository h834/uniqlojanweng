package com.google.android.gms.internal.location;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzbv extends zzbt {
    private final zzbx zza;

    public zzbv(zzbx zzbxVar, int i10) {
        super(zzbxVar.size(), i10);
        this.zza = zzbxVar;
    }

    @Override // com.google.android.gms.internal.location.zzbt
    public final Object zza(int i10) {
        return this.zza.get(i10);
    }
}
