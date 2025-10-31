package com.google.android.gms.internal.p000authapi;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import fb.d;
import java.util.List;
import za.m;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class zbaq extends c {
    private static final a.g zba;
    private static final a.AbstractC0105a zbb;
    private static final a zbc;

    static {
        a.g gVar = new a.g();
        zba = gVar;
        zbao zbaoVar = new zbao();
        zbb = zbaoVar;
        zbc = new a("Auth.Api.Identity.Authorization.API", zbaoVar, gVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zbaq(@NonNull Activity activity, @NonNull m mVar) {
        super(activity, (a<m>) r0, new m(r4), c.a.f8499c);
        a aVar = zbc;
        String str = mVar.f38269a;
        if (str != null) {
            r.f(str);
        }
        String zba2 = zbbj.zba();
        r.f(zba2);
    }

    public final Task<za.a> authorize(@NonNull AuthorizationRequest authorizationRequest) {
        boolean z10;
        String str;
        Account account;
        boolean z11;
        String str2;
        boolean z12;
        boolean z13;
        boolean z14;
        r.j(authorizationRequest);
        List list = authorizationRequest.f8419a;
        if (list != null && !list.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.a("requestedScopes cannot be null or empty", z10);
        String str3 = null;
        String str4 = authorizationRequest.f8424f;
        if (str4 != null) {
            r.f(str4);
            str = str4;
        } else {
            str = null;
        }
        Account account2 = authorizationRequest.f8423e;
        if (account2 != null) {
            account = account2;
        } else {
            account = null;
        }
        boolean z15 = authorizationRequest.f8422d;
        String str5 = authorizationRequest.f8420b;
        if (z15 && str5 != null) {
            str3 = str5;
            z11 = true;
        } else {
            z11 = false;
        }
        if (authorizationRequest.f8421c && str5 != null) {
            if (str3 != null && !str3.equals(str5)) {
                z14 = false;
            } else {
                z14 = true;
            }
            r.a("two different server client ids provided", z14);
            z13 = authorizationRequest.f8426p;
            str2 = str5;
            z12 = true;
        } else {
            str2 = str3;
            z12 = false;
            z13 = false;
        }
        final AuthorizationRequest authorizationRequest2 = new AuthorizationRequest(list, str2, z12, z11, account, str, ((m) getApiOptions()).f38269a, z13);
        s.a aVar = new s.a();
        aVar.f8632c = new d[]{zbbi.zbc};
        aVar.f8630a = new p() { // from class: com.google.android.gms.internal.auth-api.zban
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void accept(Object obj, Object obj2) {
                zbaq zbaqVar = zbaq.this;
                AuthorizationRequest authorizationRequest3 = authorizationRequest2;
                zbap zbapVar = new zbap(zbaqVar, (TaskCompletionSource) obj2);
                zbaa zbaaVar = (zbaa) ((zbw) obj).getService();
                r.j(authorizationRequest3);
                zbaaVar.zbc(zbapVar, authorizationRequest3);
            }
        };
        aVar.f8631b = false;
        aVar.f8633d = 1534;
        return doRead(aVar.a());
    }

    public final za.a getAuthorizationResultFromIntent(Intent intent) {
        if (intent != null) {
            Status status = (Status) gb.d.a(intent, "status", Status.CREATOR);
            if (status != null) {
                if (status.X()) {
                    za.a aVar = (za.a) gb.d.a(intent, "authorization_result", za.a.CREATOR);
                    if (aVar != null) {
                        return aVar;
                    }
                    throw new ApiException(Status.f8487i);
                }
                throw new ApiException(status);
            }
            throw new ApiException(Status.f8489q);
        }
        throw new ApiException(Status.f8487i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zbaq(@NonNull Context context, @NonNull m mVar) {
        super(context, (a<m>) r0, new m(r4), c.a.f8499c);
        a aVar = zbc;
        String str = mVar.f38269a;
        if (str != null) {
            r.f(str);
        }
        String zba2 = zbbj.zba();
        r.f(zba2);
    }
}
