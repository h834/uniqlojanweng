package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import fb.d;
import ua.g;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzab extends c implements zzg {
    private static final a.g zza;
    private static final a.AbstractC0105a zzb;
    private static final a zzc;
    private static final ib.a zzd;
    private final Context zze;

    static {
        a.g gVar = new a.g();
        zza = gVar;
        zzv zzvVar = new zzv();
        zzb = zzvVar;
        zzc = new a("GoogleAuthService.API", zzvVar, gVar);
        zzd = new ib.a("Auth", "GoogleAuthServiceClient");
    }

    public zzab(@NonNull Context context) {
        super(context, (a<a.d.c>) zzc, a.d.f8498k, c.a.f8499c);
        this.zze = context;
    }

    public static void zzf(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        boolean trySetException;
        if (status.X()) {
            trySetException = taskCompletionSource.trySetResult(obj);
        } else {
            trySetException = taskCompletionSource.trySetException(b.a(status));
        }
        if (!trySetException) {
            zzd.f("The task is already complete.", new Object[0]);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zza(final zzbw zzbwVar) {
        s.a aVar = new s.a();
        aVar.f8632c = new d[]{g.f32482c};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth.zzt
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                zzab zzabVar = zzab.this;
                ((zzp) ((zzi) obj).getService()).zzd(new zzx(zzabVar, (TaskCompletionSource) obj2), zzbwVar);
            }
        };
        aVar.f8633d = 1513;
        return doWrite(aVar.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzb(@NonNull final ua.b bVar) {
        if (bVar != null) {
            s.a aVar = new s.a();
            aVar.f8632c = new d[]{g.f32481b};
            aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth.zzu
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.p
                public final void accept(Object obj, Object obj2) {
                    zzab zzabVar = zzab.this;
                    ua.b bVar2 = bVar;
                    ((zzp) ((zzi) obj).getService()).zze(new zzz(zzabVar, (TaskCompletionSource) obj2), bVar2);
                }
            };
            aVar.f8633d = 1515;
            return doWrite(aVar.a());
        }
        throw new NullPointerException("request cannot be null.");
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzc(@NonNull final Account account, @NonNull final String str, final Bundle bundle) {
        if (account != null) {
            r.g("Scope cannot be null!", str);
            s.a aVar = new s.a();
            aVar.f8632c = new d[]{g.f32482c};
            aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth.zzs
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.p
                public final void accept(Object obj, Object obj2) {
                    zzab zzabVar = zzab.this;
                    ((zzp) ((zzi) obj).getService()).zzf(new zzw(zzabVar, (TaskCompletionSource) obj2), account, str, bundle);
                }
            };
            aVar.f8633d = 1512;
            return doWrite(aVar.a());
        }
        throw new NullPointerException("Account name cannot be null!");
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzd(@NonNull final Account account) {
        if (account != null) {
            s.a aVar = new s.a();
            aVar.f8632c = new d[]{g.f32481b};
            aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth.zzr
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.p
                public final void accept(Object obj, Object obj2) {
                    zzab zzabVar = zzab.this;
                    ((zzp) ((zzi) obj).getService()).zzg(new zzaa(zzabVar, (TaskCompletionSource) obj2), account);
                }
            };
            aVar.f8633d = 1517;
            return doWrite(aVar.a());
        }
        throw new NullPointerException("account cannot be null.");
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zze(@NonNull final String str) {
        if (str != null) {
            s.a aVar = new s.a();
            aVar.f8632c = new d[]{g.f32481b};
            aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth.zzq
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.p
                public final void accept(Object obj, Object obj2) {
                    zzab zzabVar = zzab.this;
                    ((zzp) ((zzi) obj).getService()).zzh(new zzy(zzabVar, (TaskCompletionSource) obj2), str);
                }
            };
            aVar.f8633d = 1514;
            return doWrite(aVar.a());
        }
        throw new NullPointerException("Client package name cannot be null!");
    }
}
