package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import zr.l0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzgn implements zzgm {

    @NotNull
    private final Context zza;

    @NotNull
    private final Map zzb = l0.f(new Pair(2, "activity"), new Pair(3, "phone"), new Pair(4, "input_method"), new Pair(5, "audio"));

    public zzgn(@NotNull Context context) {
        this.zza = context;
    }

    @Override // com.google.android.recaptcha.internal.zzgm
    public final /* synthetic */ Object cs(Object[] objArr) {
        return zzgl.zza(this, objArr);
    }

    @Override // com.google.android.recaptcha.internal.zzgm
    public final Object zza(@NotNull Object... objArr) {
        Object obj = objArr[0];
        if (true != (obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            Object obj2 = this.zzb.get(Integer.valueOf(num.intValue()));
            if (obj2 != null) {
                return this.zza.getSystemService((String) obj2);
            }
            throw new zzby(4, 4, null);
        }
        throw new zzby(4, 5, null);
    }
}
