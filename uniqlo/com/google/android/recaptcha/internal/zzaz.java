package com.google.android.recaptcha.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import ms.j;
import org.jetbrains.annotations.NotNull;
import zr.k0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzaz extends j implements Function0 {
    final /* synthetic */ zzbc[] zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaz(zzbc[] zzbcVarArr) {
        super(0);
        this.zza = zzbcVarArr;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Map invoke() {
        int a10 = k0.a(3);
        if (a10 < 16) {
            a10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        for (int i10 = 0; i10 < 3; i10++) {
            zzbc zzbcVar = this.zza[i10];
            linkedHashMap.put(Integer.valueOf(zzbcVar.zza()), zzbcVar.zzb());
        }
        return linkedHashMap;
    }
}
