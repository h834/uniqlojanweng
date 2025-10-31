package com.google.android.gms.internal.gtm;

import java.io.InputStream;

/* compiled from: com.google.android.gms:play-services-tagmanager-v4-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzrl extends zzuz<zzrl, zzrk> implements zzwl {
    private static final zzrl zza;
    private int zze;
    private long zzf;
    private zzaa zzg;
    private zzai zzh;
    private byte zzi = 2;

    static {
        zzrl zzrlVar = new zzrl();
        zza = zzrlVar;
        zzuz.zzak(zzrl.class, zzrlVar);
    }

    private zzrl() {
    }

    public static zzrk zze() {
        return zza.zzY();
    }

    public static zzrl zzg(InputStream inputStream, zzuj zzujVar) {
        return (zzrl) zzuz.zzac(zza, inputStream, zzujVar);
    }

    public static /* synthetic */ void zzh(zzrl zzrlVar, long j10) {
        zzrlVar.zze |= 1;
        zzrlVar.zzf = j10;
    }

    public static /* synthetic */ void zzi(zzrl zzrlVar, zzaa zzaaVar) {
        zzaaVar.getClass();
        zzrlVar.zzg = zzaaVar;
        zzrlVar.zze |= 2;
    }

    public static /* synthetic */ void zzj(zzrl zzrlVar, zzai zzaiVar) {
        zzaiVar.getClass();
        zzrlVar.zzh = zzaiVar;
        zzrlVar.zze |= 4;
    }

    public final long zza() {
        return this.zzf;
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
                    return new zzrk(null);
                }
                return new zzrl();
            }
            return zzuz.zzaj(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔂ\u0000\u0002ᔉ\u0001\u0003ᐉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        return Byte.valueOf(this.zzi);
    }

    public final zzaa zzc() {
        zzaa zzaaVar = this.zzg;
        if (zzaaVar == null) {
            return zzaa.zzl();
        }
        return zzaaVar;
    }

    public final zzai zzd() {
        zzai zzaiVar = this.zzh;
        if (zzaiVar == null) {
            return zzai.zzf();
        }
        return zzaiVar;
    }

    public final boolean zzk() {
        if ((this.zze & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean zzl() {
        if ((this.zze & 4) != 0) {
            return true;
        }
        return false;
    }
}
