package com.google.android.gms.internal.p001authapiphone;

import ab.a;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import fb.d;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.0.2 */
/* loaded from: classes.dex */
public final class zzab extends a {
    public zzab(Activity activity) {
        super(activity);
    }

    @Override // ab.a
    public final Task<Void> startSmsRetriever() {
        s.a aVar = new s.a();
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api-phone.zzx
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzg(new zzz(zzab.this, (TaskCompletionSource) obj2));
            }
        };
        aVar.f8632c = new d[]{zzac.zzc};
        aVar.f8633d = 1567;
        return doWrite(aVar.a());
    }

    @Override // ab.a
    public final Task<Void> startSmsUserConsent(final String str) {
        s.a aVar = new s.a();
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api-phone.zzy
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzh(str, new zzaa(zzab.this, (TaskCompletionSource) obj2));
            }
        };
        aVar.f8632c = new d[]{zzac.zzd};
        aVar.f8633d = 1568;
        return doWrite(aVar.a());
    }

    public zzab(Context context) {
        super(context);
    }
}
