package com.google.android.gms.internal.auth;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import bb.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import wa.b;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzbo extends c {
    public zzbo(@NonNull Activity activity, wa.c cVar) {
        super(activity, b.f34130a, cVar == null ? wa.c.f34131b : cVar, c.a.f8499c);
    }

    public final Task<String> getSpatulaHeader() {
        s.a aVar = new s.a();
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth.zzbk
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                ((zzbh) ((zzbe) obj).getService()).zzd(new zzbn(zzbo.this, (TaskCompletionSource) obj2));
            }
        };
        aVar.f8633d = 1520;
        return doRead(aVar.a());
    }

    public final Task<bb.b> performProxyRequest(@NonNull final a aVar) {
        s.a aVar2 = new s.a();
        aVar2.f8630a = new p() { // from class: com.google.android.gms.internal.auth.zzbl
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                zzbo zzboVar = zzbo.this;
                a aVar3 = aVar;
                ((zzbh) ((zzbe) obj).getService()).zze(new zzbm(zzboVar, (TaskCompletionSource) obj2), aVar3);
            }
        };
        aVar2.f8633d = 1518;
        return doWrite(aVar2.a());
    }

    public zzbo(@NonNull Context context, wa.c cVar) {
        super(context, b.f34130a, cVar == null ? wa.c.f34131b : cVar, c.a.f8499c);
    }
}
