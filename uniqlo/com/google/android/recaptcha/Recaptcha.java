package com.google.android.recaptcha;

import android.app.Application;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzco;
import com.google.android.recaptcha.internal.zzcx;
import cs.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import yr.h;
import yr.i;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
@Metadata
/* loaded from: classes2.dex */
public final class Recaptcha {

    @NotNull
    public static final Recaptcha INSTANCE = new Recaptcha();

    private Recaptcha() {
    }

    @NonNull
    /* renamed from: getClient-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m0getClientBWLJW6A$default(@NonNull Recaptcha recaptcha, @NonNull Application application, @NonNull String str, long j10, @NonNull a aVar, int i10, @NonNull Object obj) {
        if ((i10 & 4) != 0) {
            j10 = 10000;
        }
        return recaptcha.m1getClientBWLJW6A(application, str, j10, aVar);
    }

    @NotNull
    public static final Task<RecaptchaTasksClient> getTasksClient(@NonNull Application application, @NonNull String str) {
        return zzco.zzh(application, str, 10000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: getClient-BWLJW6A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1getClientBWLJW6A(@NonNull Application application, @NonNull String str, long j10, @NonNull a<? super h<? extends RecaptchaClient>> aVar) {
        Recaptcha$getClient$1 recaptcha$getClient$1;
        int i10;
        try {
            if (aVar instanceof Recaptcha$getClient$1) {
                recaptcha$getClient$1 = (Recaptcha$getClient$1) aVar;
                int i11 = recaptcha$getClient$1.zzc;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    recaptcha$getClient$1.zzc = i11 - Integer.MIN_VALUE;
                    Recaptcha$getClient$1 recaptcha$getClient$12 = recaptcha$getClient$1;
                    Object obj = recaptcha$getClient$12.zza;
                    ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                    i10 = recaptcha$getClient$12.zzc;
                    if (i10 == 0) {
                        if (i10 == 1) {
                            i.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        i.b(obj);
                        h.a aVar3 = h.f37737b;
                        zzco zzcoVar = zzco.zza;
                        recaptcha$getClient$12.zzc = 1;
                        obj = zzco.zzg(application, str, j10, null, recaptcha$getClient$12);
                        if (obj == aVar2) {
                            return aVar2;
                        }
                    }
                    zzcx zzcxVar = (zzcx) obj;
                    h.a aVar4 = h.f37737b;
                    return zzcxVar;
                }
            }
            if (i10 == 0) {
            }
            zzcx zzcxVar2 = (zzcx) obj;
            h.a aVar42 = h.f37737b;
            return zzcxVar2;
        } catch (Throwable th2) {
            h.a aVar5 = h.f37737b;
            return i.a(th2);
        }
        recaptcha$getClient$1 = new Recaptcha$getClient$1(this, aVar);
        Recaptcha$getClient$1 recaptcha$getClient$122 = recaptcha$getClient$1;
        Object obj2 = recaptcha$getClient$122.zza;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = recaptcha$getClient$122.zzc;
    }

    @NotNull
    public static final Task<RecaptchaTasksClient> getTasksClient(@NonNull Application application, @NonNull String str, long j10) {
        return zzco.zzh(application, str, j10);
    }
}
