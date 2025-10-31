package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class i0 implements e.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.api.e f8739a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f8740b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f8741c;

    public i0(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, aj.t tVar) {
        this.f8739a = basePendingResult;
        this.f8740b = taskCompletionSource;
        this.f8741c = tVar;
    }

    @Override // com.google.android.gms.common.api.e.a
    public final void a(Status status) {
        boolean X = status.X();
        TaskCompletionSource taskCompletionSource = this.f8740b;
        if (X) {
            this.f8741c.a(this.f8739a.await(0L, TimeUnit.MILLISECONDS));
            taskCompletionSource.setResult(null);
            return;
        }
        taskCompletionSource.setException(b.a(status));
    }
}
