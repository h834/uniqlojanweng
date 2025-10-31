package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.g;
import va.a;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzal {
    private static final Status zza = new Status(13, null, null, null);

    public final e<Object> addWorkAccount(d dVar, String str) {
        return dVar.b(new zzae(this, a.f33262a, dVar, str));
    }

    public final e<g> removeWorkAccount(d dVar, Account account) {
        return dVar.b(new zzag(this, a.f33262a, dVar, account));
    }

    public final void setWorkAuthenticatorEnabled(d dVar, boolean z10) {
        setWorkAuthenticatorEnabledWithResult(dVar, z10);
    }

    public final e<g> setWorkAuthenticatorEnabledWithResult(d dVar, boolean z10) {
        return dVar.b(new zzac(this, a.f33262a, dVar, z10));
    }
}
