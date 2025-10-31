package com.google.android.recaptcha.internal;

import com.facebook.stetho.websocket.CloseCodes;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzbr {

    @NotNull
    public static final zzbr zza = new zzbr(9999);

    @NotNull
    public static final zzbr zzb = new zzbr(1004);

    @NotNull
    public static final zzbr zzc = new zzbr(1005);

    @NotNull
    public static final zzbr zzd = new zzbr(CloseCodes.CLOSED_ABNORMALLY);

    @NotNull
    public static final zzbr zze = new zzbr(1007);

    @NotNull
    public static final zzbr zzf = new zzbr(1008);

    @NotNull
    public static final zzbr zzg = new zzbr(1009);

    @NotNull
    public static final zzbr zzh = new zzbr(1010);
    private final int zzi;

    private zzbr(int i10) {
        this.zzi = i10;
    }

    public final int zza() {
        return this.zzi;
    }
}
