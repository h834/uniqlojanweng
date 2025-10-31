package com.google.android.recaptcha.internal;

import cs.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.e;
import org.jetbrains.annotations.NotNull;
import ws.h0;
import yr.h;
import yr.i;
import zr.b0;
import zr.u;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzl {
    public zzdc zza;

    @NotNull
    private final List zzb;

    public zzl() {
        this(null, 1, null);
    }

    private final void zzg(zze... zzeVarArr) {
        u.m(this.zzb, zzeVarArr);
    }

    @NotNull
    public final zzdc zza() {
        zzdc zzdcVar = this.zza;
        if (zzdcVar != null) {
            return zzdcVar;
        }
        return null;
    }

    public final Object zzb(@NotNull String str, long j10, @NotNull a aVar) {
        return h0.b(new zzh(this, str, j10, null), aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(long j10, @NotNull zzpq zzpqVar, @NotNull a aVar) {
        zzi zziVar;
        int i10;
        if (aVar instanceof zzi) {
            zziVar = (zzi) aVar;
            int i11 = zziVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zziVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zziVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zziVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    zzk zzkVar = new zzk(this, j10, zzpqVar, null);
                    zziVar.zzc = 1;
                    obj = h0.b(zzkVar, zziVar);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                }
                return ((h) obj).f37738a;
            }
        }
        zziVar = new zzi(this, aVar);
        Object obj2 = zziVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zziVar.zzc;
        if (i10 == 0) {
        }
        return ((h) obj2).f37738a;
    }

    @NotNull
    public final List zzd() {
        return this.zzb;
    }

    public final void zze(@NotNull zze... zzeVarArr) {
        zzg((zze[]) Arrays.copyOf(zzeVarArr, 2));
    }

    public final void zzf(@NotNull zzqf zzqfVar) {
        Iterator it = this.zzb.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zzk(zzqfVar);
        }
    }

    public zzl(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        b0 b0Var = b0.f39229a;
        this.zzb = new ArrayList();
        zze[] array = new zze[0];
        b0Var.getClass();
        Intrinsics.checkNotNullParameter(array, "array");
        zze[] zzeVarArr = (zze[]) e.b(b0Var, array);
        zzg((zze[]) Arrays.copyOf(zzeVarArr, zzeVarArr.length));
    }
}
