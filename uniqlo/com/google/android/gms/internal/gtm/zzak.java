package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzak extends zzuv<zzak, zzal> {
    private static final zzvf<Integer, zzao> zze = new zzvf<Integer, zzao>() { // from class: com.google.android.gms.internal.gtm.zzak.1
        @Override // com.google.android.gms.internal.gtm.zzvf
        /* renamed from: zza, reason: merged with bridge method [inline-methods] */
        public zzao zzb(Integer num) {
            zzao zzb = zzao.zzb(num.intValue());
            if (zzb == null) {
                return zzao.ESCAPE_HTML;
            }
            return zzb;
        }
    };
    private static final zzak zzf;
    private int zzg;
    private long zzo;
    private boolean zzp;
    private boolean zzs;
    private byte zzt = 2;
    private int zzh = 1;
    private String zzi = "";
    private zzvh<zzak> zzj = zzuz.zzag();
    private zzvh<zzak> zzk = zzuz.zzag();
    private zzvh<zzak> zzl = zzuz.zzag();
    private String zzm = "";
    private String zzn = "";
    private zzvh<zzak> zzq = zzuz.zzag();
    private zzve zzr = zzuz.zzaf();

    static {
        zzak zzakVar = new zzak();
        zzf = zzakVar;
        zzuz.zzak(zzak.class, zzakVar);
    }

    private zzak() {
    }

    public static /* synthetic */ void zzA(zzak zzakVar, String str) {
        str.getClass();
        zzakVar.zzg |= 4;
        zzakVar.zzm = str;
    }

    public static /* synthetic */ void zzB(zzak zzakVar, String str) {
        str.getClass();
        zzakVar.zzg |= 8;
        zzakVar.zzn = str;
    }

    public static /* synthetic */ void zzC(zzak zzakVar, String str) {
        str.getClass();
        zzakVar.zzg |= 2;
        zzakVar.zzi = str;
    }

    public static /* synthetic */ void zzD(zzak zzakVar, long j10) {
        zzakVar.zzg |= 16;
        zzakVar.zzo = j10;
    }

    public static /* synthetic */ void zzE(zzak zzakVar, boolean z10) {
        zzakVar.zzg |= 32;
        zzakVar.zzp = z10;
    }

    public static /* synthetic */ void zzF(zzak zzakVar, zzak zzakVar2) {
        zzakVar2.getClass();
        zzvh<zzak> zzvhVar = zzakVar.zzq;
        if (!zzvhVar.zzc()) {
            zzakVar.zzq = zzuz.zzah(zzvhVar);
        }
        zzakVar.zzq.add(zzakVar2);
    }

    public static /* synthetic */ void zzH(zzak zzakVar, Iterable iterable) {
        int i10;
        zzve zzveVar = zzakVar.zzr;
        if (!zzveVar.zzc()) {
            int size = zzveVar.size();
            if (size == 0) {
                i10 = 10;
            } else {
                i10 = size + size;
            }
            zzakVar.zzr = zzveVar.zzg(i10);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzakVar.zzr.zzh(((zzao) it.next()).zza());
        }
    }

    public static /* synthetic */ void zzJ(zzak zzakVar, boolean z10) {
        zzakVar.zzg |= 64;
        zzakVar.zzs = z10;
    }

    public static /* synthetic */ void zzK(zzak zzakVar, zzak zzakVar2) {
        zzakVar2.getClass();
        zzakVar.zzal();
        zzakVar.zzj.add(zzakVar2);
    }

    public static /* synthetic */ void zzL(zzak zzakVar, Iterable iterable) {
        zzakVar.zzal();
        zzsh.zzS(iterable, zzakVar.zzj);
    }

    public static /* synthetic */ void zzP(zzak zzakVar, int i10) {
        zzakVar.zzh = i10;
        zzakVar.zzg |= 1;
    }

    private final void zzal() {
        zzvh<zzak> zzvhVar = this.zzj;
        if (!zzvhVar.zzc()) {
            this.zzj = zzuz.zzah(zzvhVar);
        }
    }

    private final void zzam() {
        zzvh<zzak> zzvhVar = this.zzk;
        if (!zzvhVar.zzc()) {
            this.zzk = zzuz.zzah(zzvhVar);
        }
    }

    private final void zzan() {
        zzvh<zzak> zzvhVar = this.zzl;
        if (!zzvhVar.zzc()) {
            this.zzl = zzuz.zzah(zzvhVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzal zzg() {
        return (zzal) zzf.zzY();
    }

    public static zzak zzi() {
        return zzf;
    }

    public static /* synthetic */ void zzu(zzak zzakVar, zzak zzakVar2) {
        zzakVar2.getClass();
        zzakVar.zzam();
        zzakVar.zzk.add(zzakVar2);
    }

    public static /* synthetic */ void zzv(zzak zzakVar, Iterable iterable) {
        zzakVar.zzam();
        zzsh.zzS(iterable, zzakVar.zzk);
    }

    public static /* synthetic */ void zzx(zzak zzakVar, zzak zzakVar2) {
        zzakVar2.getClass();
        zzakVar.zzan();
        zzakVar.zzl.add(zzakVar2);
    }

    public static /* synthetic */ void zzy(zzak zzakVar, Iterable iterable) {
        zzakVar.zzan();
        zzsh.zzS(iterable, zzakVar.zzl);
    }

    public final boolean zzM() {
        return this.zzp;
    }

    public final boolean zzN() {
        return this.zzs;
    }

    public final int zzO() {
        int zza = zzar.zza(this.zzh);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final int zza() {
        return this.zzj.size();
    }

    @Override // com.google.android.gms.internal.gtm.zzuz
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            byte b9 = 1;
            if (i11 != 2) {
                if (i11 != 3) {
                    zzaj zzajVar = null;
                    if (i11 != 4) {
                        if (i11 != 5) {
                            if (obj == null) {
                                b9 = 0;
                            }
                            this.zzt = b9;
                            return null;
                        }
                        return zzf;
                    }
                    return new zzal(zzajVar);
                }
                return new zzak();
            }
            return zzuz.zzaj(zzf, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0005\u0005\u0001ᔌ\u0000\u0002ဈ\u0001\u0003Л\u0004Л\u0005Л\u0006ဈ\u0002\u0007ဈ\u0003\bဂ\u0004\tဇ\u0006\n\u001e\u000bЛ\fဇ\u0005", new Object[]{"zzg", "zzh", zzaq.zza, "zzi", "zzj", zzak.class, "zzk", zzak.class, "zzl", zzak.class, "zzm", "zzn", "zzo", "zzs", "zzr", zzao.zzc(), "zzq", zzak.class, "zzp"});
        }
        return Byte.valueOf(this.zzt);
    }

    public final int zzc() {
        return this.zzk.size();
    }

    public final int zzd() {
        return this.zzl.size();
    }

    public final int zze() {
        return this.zzq.size();
    }

    public final long zzf() {
        return this.zzo;
    }

    public final zzak zzj(int i10) {
        return this.zzj.get(i10);
    }

    public final zzak zzk(int i10) {
        return this.zzk.get(i10);
    }

    public final zzak zzl(int i10) {
        return this.zzl.get(i10);
    }

    public final zzak zzm(int i10) {
        return this.zzq.get(i10);
    }

    public final String zzn() {
        return this.zzn;
    }

    public final String zzo() {
        return this.zzm;
    }

    public final String zzp() {
        return this.zzi;
    }

    public final List<zzao> zzq() {
        return new zzvg(this.zzr, zze);
    }

    public final List<zzak> zzr() {
        return this.zzj;
    }

    public final List<zzak> zzs() {
        return this.zzq;
    }
}
