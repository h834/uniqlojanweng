package com.google.android.recaptcha.internal;

import android.content.Context;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import cs.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h0;
import yr.h;
import yr.i;
import zr.p;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzx extends zze {

    @NotNull
    private final zzdc zza;

    @NotNull
    private final List zzb;
    private zziv zzc;

    @NotNull
    private final Map zzd;

    public /* synthetic */ zzx(zzbl zzblVar, Context context, zzdc zzdcVar, zzbo zzboVar, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        zzdc zza = zzdcVar.zza();
        g0 zzc = zzboVar.zzc();
        List e10 = p.e(new zzad(zzdcVar.zza()), new zzp(zzdcVar.zza(), zzblVar), new zzm(zzdcVar.zza(), context.getContentResolver()), new zzn(zzdcVar.zza()), new zzag(zza, context, zzc, new zzap(context, zzc, zza, IntegrityManagerFactory.createStandard(context), 28800000L), zzbz.zza(context)));
        this.zza = zzdcVar;
        this.zzb = e10;
        this.zzd = new LinkedHashMap();
    }

    public static final /* synthetic */ String zzo(zzx zzxVar, zzri zzriVar) {
        zziv zzivVar = zzxVar.zzc;
        if (zzivVar == null) {
            zzivVar = null;
        }
        byte[] zzd = zzriVar.zzd();
        return zzca.zza(zzhz.zzh().zzi(zzd, 0, zzd.length), zzivVar);
    }

    public static final /* synthetic */ String zzp(zzx zzxVar, zzrm zzrmVar) {
        zziv zzivVar = zzxVar.zzc;
        if (zzivVar == null) {
            zzivVar = null;
        }
        byte[] zzd = zzrmVar.zzd();
        return zzca.zza(zzhz.zzh().zzi(zzd, 0, zzd.length), zzivVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzpw zzt(String str) {
        zzqm zzqmVar = (zzqm) this.zzd.remove(str);
        zzpv zzf = zzpw.zzf();
        zzf.zzd(str);
        if (zzqmVar != null) {
            byte[] zzd = ((zzqn) zzqmVar.zzj()).zzd();
            String zzi = zzhz.zzh().zzi(zzd, 0, zzd.length);
            zzpt zzf2 = zzpu.zzf();
            zzf2.zzd(zzi);
            zzf.zze(zzf2);
        }
        return (zzpw) zzf.zzj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzu(String str, zzaa zzaaVar, a aVar) {
        zzq zzqVar;
        int i10;
        if (aVar instanceof zzq) {
            zzqVar = (zzq) aVar;
            int i11 = zzqVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzqVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzqVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzqVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    zzr zzrVar = new zzr(zzaaVar, str, this, null);
                    zzqVar.zzc = 1;
                    obj = h0.b(zzrVar, zzqVar);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                }
                return obj;
            }
        }
        zzqVar = new zzq(this, aVar);
        Object obj2 = zzqVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzqVar.zzc;
        if (i10 == 0) {
        }
        return obj2;
    }

    @Override // com.google.android.recaptcha.internal.zze
    @NotNull
    public final zzdf zza(@NotNull String str) {
        zzdc zzdcVar = this.zza;
        zzdcVar.zzc(str);
        return zzdcVar.zzf(35);
    }

    @Override // com.google.android.recaptcha.internal.zze
    @NotNull
    public final zzdf zzb() {
        zzdc zzdcVar = this.zza;
        zzdcVar.zzc(zzdcVar.zzd());
        return zzdcVar.zzf(34);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzd(@NotNull String str, @NotNull a aVar) {
        return zzt(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(@NotNull String str, @NotNull a aVar) {
        zzs zzsVar;
        int i10;
        if (aVar instanceof zzs) {
            zzsVar = (zzs) aVar;
            int i11 = zzsVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzsVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzsVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzsVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    zzu zzuVar = new zzu(str, this, null);
                    zzsVar.zzc = 1;
                    obj = h0.b(zzuVar, zzsVar);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                }
                return ((h) obj).f37738a;
            }
        }
        zzsVar = new zzs(this, aVar);
        Object obj2 = zzsVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzsVar.zzc;
        if (i10 == 0) {
        }
        return ((h) obj2).f37738a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.google.android.recaptcha.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(@NotNull zzpq zzpqVar, @NotNull a aVar) {
        zzv zzvVar;
        int i10;
        if (aVar instanceof zzv) {
            zzvVar = (zzv) aVar;
            int i11 = zzvVar.zzc;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                zzvVar.zzc = i11 - Integer.MIN_VALUE;
                Object obj = zzvVar.zza;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = zzvVar.zzc;
                if (i10 == 0) {
                    if (i10 == 1) {
                        i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    zzw zzwVar = new zzw(zzpqVar, this, null);
                    zzvVar.zzc = 1;
                    obj = h0.b(zzwVar, zzvVar);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                }
                return ((h) obj).f37738a;
            }
        }
        zzvVar = new zzv(this, aVar);
        Object obj2 = zzvVar.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = zzvVar.zzc;
        if (i10 == 0) {
        }
        return ((h) obj2).f37738a;
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final void zzk(@NotNull zzqf zzqfVar) {
        Iterator it = this.zzb.iterator();
        while (it.hasNext()) {
            ((zzaa) it.next()).zze(zzqfVar);
        }
    }

    @NotNull
    public final Map zzr() {
        return this.zzd;
    }
}
