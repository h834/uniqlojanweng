package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class ai extends vd.v {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ aj f9694a;

    /* renamed from: b, reason: collision with root package name */
    private final vd.z f9695b = new vd.z("OnRequestIntegrityTokenCallback");

    /* renamed from: c, reason: collision with root package name */
    private final TaskCompletionSource f9696c;

    public ai(aj ajVar, TaskCompletionSource taskCompletionSource) {
        this.f9694a = ajVar;
        this.f9696c = taskCompletionSource;
    }

    @Override // vd.w
    public final void b(Bundle bundle) {
        k kVar;
        String str;
        this.f9694a.f9697a.d(this.f9696c);
        this.f9695b.b("onRequestIntegrityToken", new Object[0]);
        kVar = this.f9694a.f9701e;
        ApiException a10 = kVar.a(bundle);
        if (a10 != null) {
            this.f9696c.trySetException(a10);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f9696c.trySetException(new IntegrityServiceException(-100, null));
            return;
        }
        long j10 = bundle.getLong("request.token.sid");
        str = this.f9694a.f9699c;
        ah ahVar = new ah(this, str, j10);
        TaskCompletionSource taskCompletionSource = this.f9696c;
        a aVar = new a();
        aVar.b(string);
        aVar.a(ahVar);
        taskCompletionSource.trySetResult(aVar.c());
    }
}
