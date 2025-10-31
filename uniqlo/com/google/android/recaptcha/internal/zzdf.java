package com.google.android.recaptcha.internal;

import android.content.Context;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzdf {
    private static zzoa zza;

    @NotNull
    private final String zzb;

    @NotNull
    private final String zzc;

    @NotNull
    private final String zzd;
    private final String zze;

    @NotNull
    private final zzdg zzf;

    @NotNull
    private final Context zzg;
    private final Integer zzh;

    @NotNull
    private final String zzi = zznr.zzc(zznr.zzb(System.currentTimeMillis()));
    private final long zzj = System.currentTimeMillis();

    @NotNull
    private final int zzk;

    public zzdf(@NotNull int i10, @NotNull String str, @NotNull String str2, @NotNull String str3, String str4, String str5, @NotNull zzdg zzdgVar, @NotNull zzbw zzbwVar, @NotNull Context context, Integer num) {
        this.zzk = i10;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = zzdgVar;
        this.zzg = context;
        this.zzh = num;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:45:0x00fe
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    private final void zzc(int r13, com.google.android.recaptcha.internal.zzod r14) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzdf.zzc(int, com.google.android.recaptcha.internal.zzod):void");
    }

    public final void zza() {
        zzc(3, null);
    }

    public final void zzb(@NotNull zzbj zzbjVar) {
        zzoc zzg = zzod.zzg();
        zzg.zzq(String.valueOf(zzbjVar.zzb().zza()));
        zzg.zzd(zzbjVar.zza().zza());
        zzg.zzp(zzbjVar.zzc().getErrorCode().getErrorCode());
        String zzd = zzbjVar.zzd();
        if (zzd != null) {
            zzg.zze(zzd);
        }
        zzc(4, (zzod) zzg.zzj());
    }
}
