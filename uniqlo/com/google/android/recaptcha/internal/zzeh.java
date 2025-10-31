package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.k;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzeh extends zzee {

    @NotNull
    private final zzeg zza;

    @NotNull
    private final String zzb;

    public zzeh(@NotNull zzeg zzegVar, @NotNull String str, Object obj) {
        super(obj);
        this.zza = zzegVar;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzee
    public final boolean zza(@NotNull Object obj, @NotNull Method method, Object[] objArr) {
        List list;
        if (Intrinsics.a(method.getName(), this.zzb)) {
            zzeg zzegVar = this.zza;
            if (objArr == null || (list = k.b(objArr)) == null) {
                list = b0.f39229a;
            }
            zzegVar.zzb(list);
            return true;
        }
        return false;
    }
}
