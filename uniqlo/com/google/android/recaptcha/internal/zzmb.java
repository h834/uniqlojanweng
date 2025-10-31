package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzmb implements zzmk {
    private final zzlx zza;
    private final zznb zzb;
    private final boolean zzc;
    private final zzke zzd;

    private zzmb(zznb zznbVar, zzke zzkeVar, zzlx zzlxVar) {
        this.zzb = zznbVar;
        this.zzc = zzkeVar.zzj(zzlxVar);
        this.zzd = zzkeVar;
        this.zza = zzlxVar;
    }

    public static zzmb zzc(zznb zznbVar, zzke zzkeVar, zzlx zzlxVar) {
        return new zzmb(zznbVar, zzkeVar, zzlxVar);
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final int zza(Object obj) {
        zznb zznbVar = this.zzb;
        int zzb = zznbVar.zzb(zznbVar.zzd(obj));
        if (this.zzc) {
            return zzb + this.zzd.zzb(obj).zzb();
        }
        return zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final int zzb(Object obj) {
        int hashCode = this.zzb.zzd(obj).hashCode();
        if (this.zzc) {
            return (hashCode * 53) + this.zzd.zzb(obj).zza.hashCode();
        }
        return hashCode;
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final Object zze() {
        zzlx zzlxVar = this.zza;
        if (zzlxVar instanceof zzks) {
            return ((zzks) zzlxVar).zzt();
        }
        return zzlxVar.zzaa().zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final void zzf(Object obj) {
        this.zzb.zzm(obj);
        this.zzd.zzf(obj);
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final void zzg(Object obj, Object obj2) {
        zzmm.zzr(this.zzb, obj, obj2);
        if (this.zzc) {
            zzmm.zzq(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final void zzh(Object obj, zzmj zzmjVar, zzkd zzkdVar) {
        boolean zzO;
        zznb zznbVar = this.zzb;
        Object zzc = zznbVar.zzc(obj);
        zzke zzkeVar = this.zzd;
        zzki zzc2 = zzkeVar.zzc(obj);
        while (zzmjVar.zzc() != Integer.MAX_VALUE) {
            try {
                int zzd = zzmjVar.zzd();
                if (zzd != 11) {
                    if ((zzd & 7) == 2) {
                        Object zzd2 = zzkeVar.zzd(zzkdVar, this.zza, zzd >>> 3);
                        if (zzd2 != null) {
                            zzkeVar.zzg(zzmjVar, zzd2, zzkdVar, zzc2);
                        } else {
                            zzO = zznbVar.zzr(zzc, zzmjVar);
                        }
                    } else {
                        zzO = zzmjVar.zzO();
                    }
                    if (!zzO) {
                        break;
                    }
                } else {
                    Object obj2 = null;
                    int i10 = 0;
                    zziv zzivVar = null;
                    while (zzmjVar.zzc() != Integer.MAX_VALUE) {
                        int zzd3 = zzmjVar.zzd();
                        if (zzd3 == 16) {
                            i10 = zzmjVar.zzj();
                            obj2 = zzkeVar.zzd(zzkdVar, this.zza, i10);
                        } else if (zzd3 == 26) {
                            if (obj2 != null) {
                                zzkeVar.zzg(zzmjVar, obj2, zzkdVar, zzc2);
                            } else {
                                zzivVar = zzmjVar.zzp();
                            }
                        } else if (!zzmjVar.zzO()) {
                            break;
                        }
                    }
                    if (zzmjVar.zzd() == 12) {
                        if (zzivVar != null) {
                            if (obj2 != null) {
                                zzkeVar.zzh(zzivVar, obj2, zzkdVar, zzc2);
                            } else {
                                zznbVar.zzk(zzc, i10, zzivVar);
                            }
                        }
                    } else {
                        throw zzlc.zzb();
                    }
                }
            } finally {
                zznbVar.zzn(obj, zzc);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088 A[EDGE_INSN: B:24:0x0088->B:25:0x0088 BREAK  A[LOOP:1: B:10:0x004a->B:18:0x004a], SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzmk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzi(Object obj, byte[] bArr, int i10, int i11, zzik zzikVar) {
        zzks zzksVar = (zzks) obj;
        zznc zzncVar = zzksVar.zzc;
        if (zzncVar == zznc.zzc()) {
            zzncVar = zznc.zzf();
            zzksVar.zzc = zzncVar;
        }
        ((zzko) obj).zzi();
        Object obj2 = null;
        while (i10 < i11) {
            int zzi = zzil.zzi(bArr, i10, zzikVar);
            int i12 = zzikVar.zza;
            if (i12 != 11) {
                if ((i12 & 7) == 2) {
                    obj2 = this.zzd.zzd(zzikVar.zzd, this.zza, i12 >>> 3);
                    if (obj2 == null) {
                        i10 = zzil.zzh(i12, bArr, zzi, i11, zzncVar, zzikVar);
                    } else {
                        int i13 = zzmg.zza;
                        throw null;
                    }
                } else {
                    i10 = zzil.zzo(i12, bArr, zzi, i11, zzikVar);
                }
            } else {
                int i14 = 0;
                zziv zzivVar = null;
                while (zzi < i11) {
                    zzi = zzil.zzi(bArr, zzi, zzikVar);
                    int i15 = zzikVar.zza;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 != 2) {
                        if (i16 == 3) {
                            if (obj2 == null) {
                                if (i17 == 2) {
                                    zzi = zzil.zza(bArr, zzi, zzikVar);
                                    zzivVar = (zziv) zzikVar.zzc;
                                }
                            } else {
                                int i18 = zzmg.zza;
                                throw null;
                            }
                        }
                        if (i15 != 12) {
                            break;
                        } else {
                            zzi = zzil.zzo(i15, bArr, zzi, i11, zzikVar);
                        }
                    } else if (i17 == 0) {
                        zzi = zzil.zzi(bArr, zzi, zzikVar);
                        i14 = zzikVar.zza;
                        obj2 = this.zzd.zzd(zzikVar.zzd, this.zza, i14);
                    } else if (i15 != 12) {
                    }
                }
                if (zzivVar != null) {
                    zzncVar.zzj((i14 << 3) | 2, zzivVar);
                }
                i10 = zzi;
            }
        }
        if (i10 == i11) {
        } else {
            throw zzlc.zzg();
        }
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final void zzj(Object obj, zzno zznoVar) {
        Iterator zzf = this.zzd.zzb(obj).zzf();
        while (zzf.hasNext()) {
            Map.Entry entry = (Map.Entry) zzf.next();
            zzkh zzkhVar = (zzkh) entry.getKey();
            if (zzkhVar.zze() == zznn.MESSAGE) {
                zzkhVar.zzg();
                zzkhVar.zzf();
                if (entry instanceof zzlf) {
                    zznoVar.zzw(zzkhVar.zza(), ((zzlf) entry).zza().zzb());
                } else {
                    zznoVar.zzw(zzkhVar.zza(), entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zznb zznbVar = this.zzb;
        zznbVar.zzp(zznbVar.zzd(obj), zznoVar);
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final boolean zzk(Object obj, Object obj2) {
        zznb zznbVar = this.zzb;
        if (!zznbVar.zzd(obj).equals(zznbVar.zzd(obj2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zzb(obj).equals(this.zzd.zzb(obj2));
        }
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzmk
    public final boolean zzl(Object obj) {
        return this.zzd.zzb(obj).zzk();
    }
}
