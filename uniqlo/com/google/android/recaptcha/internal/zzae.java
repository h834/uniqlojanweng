package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzae extends j implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzag zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzae(zzag zzagVar, String str, a aVar) {
        super(2, aVar);
        this.zzc = zzagVar;
        this.zzd = str;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzae(this.zzc, this.zzd, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzae) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.recaptcha.internal.zzdf] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        zzaa zzaaVar;
        zzap zzapVar;
        String str;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        zzdf zzdfVar = this.zzb;
        try {
        } catch (Exception e10) {
            zzdfVar.zzb(new zzbj(zzbh.zzb, zzbg.zzab, e10.getMessage()));
            zzag zzagVar = this.zzc;
            this.zza = zzagVar;
            int i10 = 2;
            this.zzb = 2;
            if (e10 instanceof StandardIntegrityException) {
                int errorCode = ((StandardIntegrityException) e10).getErrorCode();
                if (errorCode != -100) {
                    if (errorCode != -12) {
                        if (errorCode != -3) {
                            if (errorCode != -2) {
                                if (errorCode != -1) {
                                    switch (errorCode) {
                                        case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                                            i10 = 54;
                                            break;
                                        case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                                            i10 = 53;
                                            break;
                                        case -17:
                                            i10 = 52;
                                            break;
                                        case -16:
                                            i10 = 43;
                                            break;
                                        case -15:
                                            i10 = 42;
                                            break;
                                        case -14:
                                            i10 = 41;
                                            break;
                                        default:
                                            switch (errorCode) {
                                                case -9:
                                                    i10 = 36;
                                                    break;
                                                case -8:
                                                    i10 = 35;
                                                    break;
                                                case -7:
                                                    i10 = 34;
                                                    break;
                                                case -6:
                                                    i10 = 33;
                                                    break;
                                                case -5:
                                                    i10 = 32;
                                                    break;
                                            }
                                    }
                                } else {
                                    i10 = 28;
                                }
                            } else {
                                i10 = 29;
                            }
                        } else {
                            i10 = 30;
                        }
                    } else {
                        i10 = 39;
                    }
                } else {
                    i10 = 44;
                }
            } else {
                i10 = 45;
            }
            zzrh zzf = zzri.zzf();
            zzf.zzp(i10);
            zzf.zzq(15);
            obj = zzf.zzj();
            if (obj != aVar) {
                zzaaVar = zzagVar;
            } else {
                return aVar;
            }
        }
        if (zzdfVar != 0) {
            if (zzdfVar != 1) {
                zzaaVar = (zzaa) this.zza;
                i.b(obj);
                int zza = zzaaVar.zza();
                zzrh zzrhVar = (zzrh) ((zzri) obj).zzq();
                zzrhVar.zze(zzaaVar.zza());
                return new zzy(zza, (zzri) zzrhVar.zzj());
            }
            zzdf zzdfVar2 = (zzdf) this.zza;
            i.b(obj);
            zzdfVar = zzdfVar2;
        } else {
            i.b(obj);
            zzdf zzb = zzab.zzb(this.zzc, this.zzd);
            zzag zzagVar2 = this.zzc;
            zzapVar = zzagVar2.zzb;
            str = zzagVar2.zzd;
            this.zza = zzb;
            this.zzb = 1;
            obj = zzapVar.zzc(str, this);
            zzdfVar = zzb;
            if (obj == aVar) {
                return aVar;
            }
        }
        zzdfVar.zza();
        zzag zzagVar3 = this.zzc;
        zzrj zzf2 = zzrm.zzf();
        zzrk zzf3 = zzrl.zzf();
        zzf3.zzv((String) obj);
        zzf2.zze((zzrl) zzf3.zzj());
        return zzab.zza(zzagVar3, (zzrm) zzf2.zzj());
    }
}
