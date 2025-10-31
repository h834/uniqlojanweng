package com.google.android.gms.internal.p002firebaseauthapi;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import java.util.ArrayList;
import java.util.List;
import pe.f0;
import pe.o0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzage {
    private String zza;
    private String zzb;
    private boolean zzc;
    private String zzd;
    private String zze;
    private zzagu zzf;
    private String zzg;
    private long zzh;
    private long zzi;
    private boolean zzj;
    private o0 zzk;
    private List<zzags> zzl;
    private zzal<f0> zzm;

    public zzage() {
        this.zzf = new zzagu();
        this.zzm = zzal.zzh();
    }

    public final long zza() {
        return this.zzh;
    }

    public final long zzb() {
        return this.zzi;
    }

    public final Uri zzc() {
        if (TextUtils.isEmpty(this.zze)) {
            return null;
        }
        return Uri.parse(this.zze);
    }

    @NonNull
    public final zzal<f0> zzd() {
        return this.zzm;
    }

    public final o0 zze() {
        return this.zzk;
    }

    public final zzagu zzf() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zzd;
    }

    public final String zzh() {
        return this.zzb;
    }

    @NonNull
    public final String zzi() {
        return this.zza;
    }

    public final String zzj() {
        return this.zzg;
    }

    @NonNull
    public final List<zzags> zzk() {
        return this.zzl;
    }

    @NonNull
    public final List<zzagr> zzl() {
        return this.zzf.zza();
    }

    public final boolean zzm() {
        return this.zzc;
    }

    public final boolean zzn() {
        return this.zzj;
    }

    @NonNull
    public final zzage zza(o0 o0Var) {
        this.zzk = o0Var;
        return this;
    }

    @NonNull
    public final zzage zzb(String str) {
        this.zzb = str;
        return this;
    }

    @NonNull
    public final zzage zza(String str) {
        this.zzd = str;
        return this;
    }

    @NonNull
    public final zzage zzc(String str) {
        this.zze = str;
        return this;
    }

    public zzage(String str, String str2, boolean z10, String str3, String str4, zzagu zzaguVar, String str5, String str6, long j10, long j11, boolean z11, o0 o0Var, List<zzags> list, zzal<f0> zzalVar) {
        zzagu zzaguVar2;
        this.zza = str;
        this.zzb = str2;
        this.zzc = z10;
        this.zzd = str3;
        this.zze = str4;
        if (zzaguVar == null) {
            zzaguVar2 = new zzagu();
        } else {
            List<zzagr> zza = zzaguVar.zza();
            zzagu zzaguVar3 = new zzagu();
            if (zza != null) {
                zzaguVar3.zza().addAll(zza);
            }
            zzaguVar2 = zzaguVar3;
        }
        this.zzf = zzaguVar2;
        this.zzg = str6;
        this.zzh = j10;
        this.zzi = j11;
        this.zzj = false;
        this.zzk = null;
        this.zzl = list == null ? new ArrayList<>() : list;
        this.zzm = zzalVar;
    }

    public final zzage zza(boolean z10) {
        this.zzj = z10;
        return this;
    }

    @NonNull
    public final zzage zza(zzal<f0> zzalVar) {
        r.j(zzalVar);
        this.zzm = zzalVar;
        return this;
    }

    @NonNull
    public final zzage zza(List<zzagr> list) {
        r.j(list);
        zzagu zzaguVar = new zzagu();
        this.zzf = zzaguVar;
        zzaguVar.zza().addAll(list);
        return this;
    }
}
