package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
import za.d;
import za.g;
import za.h;
import za.i;
import za.r;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class zbaw extends c implements d {
    private static final a.g zba;
    private static final a.AbstractC0105a zbb;
    private static final a zbc;
    private final String zbd;

    static {
        a.g gVar = new a.g();
        zba = gVar;
        zbat zbatVar = new zbat();
        zbb = zbatVar;
        zbc = new a("Auth.Api.Identity.CredentialSaving.API", zbatVar, gVar);
    }

    public zbaw(@NonNull Activity activity, @NonNull r rVar) {
        super(activity, (a<r>) zbc, rVar, c.a.f8499c);
        this.zbd = zbbj.zba();
    }

    public final Status getStatusFromIntent(Intent intent) {
        if (intent == null) {
            return Status.f8487i;
        }
        Status status = (Status) gb.d.a(intent, "status", Status.CREATOR);
        if (status == null) {
            return Status.f8487i;
        }
        return status;
    }

    public final Task<g> saveAccountLinkingToken(@NonNull SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest) {
        boolean z10;
        boolean z11;
        com.google.android.gms.common.internal.r.j(saveAccountLinkingTokenRequest);
        new ArrayList();
        List list = saveAccountLinkingTokenRequest.f8430d;
        String str = saveAccountLinkingTokenRequest.f8429c;
        PendingIntent pendingIntent = saveAccountLinkingTokenRequest.f8427a;
        String str2 = saveAccountLinkingTokenRequest.f8428b;
        int i10 = saveAccountLinkingTokenRequest.f8432f;
        TextUtils.isEmpty(saveAccountLinkingTokenRequest.f8431e);
        String str3 = this.zbd;
        if (pendingIntent != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.a("Consent PendingIntent cannot be null", z10);
        com.google.android.gms.common.internal.r.a("Invalid tokenType", "auth_code".equals(str2));
        com.google.android.gms.common.internal.r.a("serviceId cannot be null or empty", !TextUtils.isEmpty(str));
        if (list != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.android.gms.common.internal.r.a("scopes cannot be null", z11);
        final SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest2 = new SaveAccountLinkingTokenRequest(pendingIntent, str2, str, list, str3, i10);
        s.a aVar = new s.a();
        aVar.f8632c = new fb.d[]{zbbi.zbg};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api.zbar
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                zbaw zbawVar = zbaw.this;
                SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest3 = saveAccountLinkingTokenRequest2;
                zbau zbauVar = new zbau(zbawVar, (TaskCompletionSource) obj2);
                zbad zbadVar = (zbad) ((zbx) obj).getService();
                com.google.android.gms.common.internal.r.j(saveAccountLinkingTokenRequest3);
                zbadVar.zbc(zbauVar, saveAccountLinkingTokenRequest3);
            }
        };
        aVar.f8631b = false;
        aVar.f8633d = 1535;
        return doRead(aVar.a());
    }

    @Override // za.d
    public final Task<i> savePassword(@NonNull h hVar) {
        com.google.android.gms.common.internal.r.j(hVar);
        final h hVar2 = new h(hVar.f38254a, this.zbd, hVar.f38256c);
        s.a aVar = new s.a();
        aVar.f8632c = new fb.d[]{zbbi.zbe};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api.zbas
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                zbaw zbawVar = zbaw.this;
                h hVar3 = hVar2;
                zbav zbavVar = new zbav(zbawVar, (TaskCompletionSource) obj2);
                zbad zbadVar = (zbad) ((zbx) obj).getService();
                com.google.android.gms.common.internal.r.j(hVar3);
                zbadVar.zbd(zbavVar, hVar3);
            }
        };
        aVar.f8631b = false;
        aVar.f8633d = 1536;
        return doRead(aVar.a());
    }

    public zbaw(@NonNull Context context, @NonNull r rVar) {
        super(context, (a<r>) zbc, rVar, c.a.f8499c);
        this.zbd = zbbj.zba();
    }
}
