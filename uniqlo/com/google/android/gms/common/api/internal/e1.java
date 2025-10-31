package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class e1 extends m0 {

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f8528b;

    public e1(int i10, TaskCompletionSource taskCompletionSource) {
        super(i10);
        this.f8528b = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void a(@NonNull Status status) {
        this.f8528b.trySetException(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void b(@NonNull RuntimeException runtimeException) {
        this.f8528b.trySetException(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void c(g0 g0Var) {
        try {
            h(g0Var);
        } catch (DeadObjectException e10) {
            a(l1.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(l1.e(e11));
        } catch (RuntimeException e12) {
            this.f8528b.trySetException(e12);
        }
    }

    public abstract void h(g0 g0Var);
}
