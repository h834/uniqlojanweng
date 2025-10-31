package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
final class bl extends bi {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f9757c;

    /* renamed from: d, reason: collision with root package name */
    private final vd.z f9758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super(bnVar, taskCompletionSource);
        this.f9757c = bnVar;
        this.f9758d = new vd.z("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.bi, vd.r
    public final void e(Bundle bundle) {
        k kVar;
        super.e(bundle);
        this.f9758d.b("onWarmUpExpressIntegrityToken", new Object[0]);
        kVar = this.f9757c.f9765f;
        ApiException a10 = kVar.a(bundle);
        if (a10 != null) {
            this.f9751a.trySetException(a10);
        } else {
            this.f9751a.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
