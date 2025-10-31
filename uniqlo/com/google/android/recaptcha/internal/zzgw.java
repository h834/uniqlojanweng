package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import zr.l0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzgw {
    @NotNull
    public static final Map zza() {
        LinkedHashMap g4 = l0.g(new Pair(-4, zzbg.zzo), new Pair(-12, zzbg.zzp), new Pair(-6, zzbg.zzk), new Pair(-11, zzbg.zzm), new Pair(-13, zzbg.zzq), new Pair(-14, zzbg.zzr), new Pair(-2, zzbg.zzl), new Pair(-7, zzbg.zzs), new Pair(-5, zzbg.zzt), new Pair(-9, zzbg.zzu), new Pair(-8, zzbg.zzE), new Pair(-15, zzbg.zzn), new Pair(-1, zzbg.zzv), new Pair(-3, zzbg.zzx), new Pair(-10, zzbg.zzy));
        int i10 = Build.VERSION.SDK_INT;
        g4.put(-16, zzbg.zzw);
        g4.put(1, zzbg.zzA);
        g4.put(2, zzbg.zzB);
        g4.put(0, zzbg.zzC);
        g4.put(3, zzbg.zzD);
        if (i10 >= 29) {
            g4.put(4, zzbg.zzz);
        }
        return g4;
    }
}
