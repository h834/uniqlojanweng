package com.google.android.gms.common.api.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class h1 extends l1 {

    /* renamed from: b, reason: collision with root package name */
    public final c f8569b;

    public h1(int i10, c cVar) {
        super(i10);
        if (cVar != null) {
            this.f8569b = cVar;
            return;
        }
        throw new NullPointerException("Null methods are not runnable.");
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void a(@NonNull Status status) {
        try {
            this.f8569b.setFailedResult(status);
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void b(@NonNull RuntimeException runtimeException) {
        try {
            this.f8569b.setFailedResult(new Status(10, ag.x.h(runtimeException.getClass().getSimpleName(), ": ", runtimeException.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void c(g0 g0Var) {
        try {
            this.f8569b.run(g0Var.f8555b);
        } catch (RuntimeException e10) {
            b(e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void d(@NonNull x xVar, boolean z10) {
        Boolean valueOf = Boolean.valueOf(z10);
        Map map = xVar.f8658a;
        c cVar = this.f8569b;
        map.put(cVar, valueOf);
        cVar.addStatusListener(new v(xVar, cVar));
    }
}
