package com.google.android.gms.internal.p001authapiphone;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import fb.d;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.0.2 */
/* loaded from: classes.dex */
public final class zzr extends c {
    private static final a.g zza;
    private static final a.AbstractC0105a zzb;
    private static final a zzc;

    static {
        a.g gVar = new a.g();
        zza = gVar;
        zzn zznVar = new zzn();
        zzb = zznVar;
        zzc = new a("SmsCodeAutofill.API", zznVar, gVar);
    }

    public zzr(Activity activity) {
        super(activity, (a<a.d.c>) zzc, a.d.f8498k, c.a.f8499c);
    }

    public final Task<Integer> checkPermissionState() {
        s.a aVar = new s.a();
        aVar.f8632c = new d[]{zzac.zza};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api-phone.zzk
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzc(new zzp(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        aVar.f8633d = 1564;
        return doRead(aVar.a());
    }

    public final Task<Boolean> hasOngoingSmsRequest(final String str) {
        r.j(str);
        r.a("The package name cannot be empty.", !str.isEmpty());
        s.a aVar = new s.a();
        aVar.f8632c = new d[]{zzac.zza};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api-phone.zzl
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzd(str, new zzq(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        aVar.f8633d = 1565;
        return doRead(aVar.a());
    }

    public final Task<Void> startSmsCodeRetriever() {
        s.a aVar = new s.a();
        aVar.f8632c = new d[]{zzac.zza};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api-phone.zzm
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zze(new zzo(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        aVar.f8633d = 1563;
        return doWrite(aVar.a());
    }

    public zzr(Context context) {
        super(context, (a<a.d.c>) zzc, a.d.f8498k, c.a.f8499c);
    }
}
