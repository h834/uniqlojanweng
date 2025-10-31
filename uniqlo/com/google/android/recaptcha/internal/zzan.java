package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import ms.y;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.q0;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
final class zzan extends j implements Function2 {
    long zza;
    boolean zzb;
    int zzc;
    final /* synthetic */ zzap zzd;
    final /* synthetic */ zzdf zze;
    final /* synthetic */ y zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzan(zzap zzapVar, zzdf zzdfVar, y yVar, a aVar) {
        super(2, aVar);
        this.zzd = zzapVar;
        this.zze = zzdfVar;
        this.zzf = yVar;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzan(this.zzd, this.zze, this.zzf, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzan) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0089  */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Throwable, T] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004b -> B:6:0x0026). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0084 -> B:5:0x0085). Please report as a decompilation issue!!! */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        long j10;
        zzan zzanVar;
        boolean z10;
        StandardIntegrityException e10;
        boolean z11;
        int errorCode;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zzc;
        if (i10 != 0) {
            if (i10 != 1) {
                boolean z12 = this.zzb;
                j10 = this.zza;
                i.b(obj);
                z10 = z12;
                zzanVar = this;
                j10 += j10;
                if (z10) {
                    try {
                    } catch (Exception e11) {
                        e10 = e11;
                        zzanVar.zzf.f23716a = e10;
                        if (!(e10 instanceof StandardIntegrityException) && ((errorCode = e10.getErrorCode()) == -100 || errorCode == -18 || errorCode == -12 || errorCode == -8 || errorCode == -3)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            zzanVar.zza = j10;
                            zzanVar.zzb = true;
                            zzanVar.zzc = 2;
                            if (q0.a(j10, zzanVar) != aVar) {
                                z10 = z11;
                                j10 += j10;
                                if (z10) {
                                }
                            } else {
                                return aVar;
                            }
                        } else {
                            throw e10;
                        }
                    }
                    zzap zzapVar = zzanVar.zzd;
                    zzanVar.zza = j10;
                    zzanVar.zzc = 1;
                    obj = zzapVar.zzi(zzanVar);
                    if (obj == aVar) {
                        return aVar;
                    }
                    zzanVar.zzd.zzf().i0((StandardIntegrityManager.StandardIntegrityTokenProvider) obj);
                    zzanVar.zzd.zze = zzat.zzc;
                    zzanVar.zze.zza();
                    z10 = false;
                    if (z10) {
                        return Unit.f21786a;
                    }
                }
            } else {
                j10 = this.zza;
                try {
                    i.b(obj);
                    zzanVar = this;
                } catch (Exception e12) {
                    e10 = e12;
                    zzanVar = this;
                    zzanVar.zzf.f23716a = e10;
                    if (!(e10 instanceof StandardIntegrityException)) {
                    }
                    z11 = false;
                    if (!z11) {
                    }
                }
                zzanVar.zzd.zzf().i0((StandardIntegrityManager.StandardIntegrityTokenProvider) obj);
                zzanVar.zzd.zze = zzat.zzc;
                zzanVar.zze.zza();
                z10 = false;
                if (z10) {
                }
            }
        } else {
            i.b(obj);
            j10 = 1000;
            zzanVar = this;
            z10 = true;
            if (z10) {
            }
        }
    }
}
