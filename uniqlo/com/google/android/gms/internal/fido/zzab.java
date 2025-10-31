package com.google.android.gms.internal.fido;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.internal.e;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class zzab extends a.AbstractC0105a {
    @Override // com.google.android.gms.common.api.a.AbstractC0105a
    public final /* synthetic */ a.f buildClient(Context context, Looper looper, e eVar, Object obj, d.a aVar, d.b bVar) {
        return new zzac(context, looper, eVar, aVar, bVar);
    }
}
