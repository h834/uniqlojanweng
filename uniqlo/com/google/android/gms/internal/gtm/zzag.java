package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzag extends zzuz<zzag, zzaf> implements zzwl {
    private static final zzag zza;
    private int zze;
    private zzak zzg;
    private zzw zzh;
    private byte zzi = 2;
    private String zzf = "";

    static {
        zzag zzagVar = new zzag();
        zza = zzagVar;
        zzuz.zzak(zzag.class, zzagVar);
    }

    private zzag() {
    }

    public final zzw zza() {
        zzw zzwVar = this.zzh;
        if (zzwVar == null) {
            return zzw.zzc();
        }
        return zzwVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzuz
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            byte b9 = 1;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            if (obj == null) {
                                b9 = 0;
                            }
                            this.zzi = b9;
                            return null;
                        }
                        return zza;
                    }
                    return new zzaf(null);
                }
                return new zzag();
            }
            return zzuz.zzaj(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0002\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        return Byte.valueOf(this.zzi);
    }

    public final String zzd() {
        return this.zzf;
    }

    public final boolean zze() {
        if ((this.zze & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean zzf() {
        if ((this.zze & 1) != 0) {
            return true;
        }
        return false;
    }
}
