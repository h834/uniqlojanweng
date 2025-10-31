package com.google.android.gms.internal.auth;

import bb.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.r;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzbt {
    public final e<Object> getSpatulaHeader(d dVar) {
        r.j(dVar);
        return dVar.b(new zzbs(this, dVar));
    }

    public final e<Object> performProxyRequest(d dVar, a aVar) {
        r.j(dVar);
        r.j(aVar);
        return dVar.b(new zzbq(this, dVar, aVar));
    }
}
