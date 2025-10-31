package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class j1 extends m0 {

    /* renamed from: b, reason: collision with root package name */
    public final s f8584b;

    /* renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f8585c;

    /* renamed from: d, reason: collision with root package name */
    public final q f8586d;

    public j1(int i10, s sVar, TaskCompletionSource taskCompletionSource, q qVar) {
        super(i10);
        this.f8585c = taskCompletionSource;
        this.f8584b = sVar;
        this.f8586d = qVar;
        if (i10 == 2 && sVar.f8628b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void a(@NonNull Status status) {
        ((a7.g) this.f8586d).getClass();
        this.f8585c.trySetException(com.google.android.gms.common.internal.b.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void b(@NonNull RuntimeException runtimeException) {
        this.f8585c.trySetException(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void c(g0 g0Var) {
        TaskCompletionSource taskCompletionSource = this.f8585c;
        try {
            s sVar = this.f8584b;
            ((b1) sVar).f8520d.f8630a.accept(g0Var.f8555b, taskCompletionSource);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(l1.e(e11));
        } catch (RuntimeException e12) {
            taskCompletionSource.trySetException(e12);
        }
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final void d(@NonNull x xVar, boolean z10) {
        Boolean valueOf = Boolean.valueOf(z10);
        Map map = xVar.f8659b;
        TaskCompletionSource taskCompletionSource = this.f8585c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new w(xVar, taskCompletionSource));
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final boolean f(g0 g0Var) {
        return this.f8584b.f8628b;
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final fb.d[] g(g0 g0Var) {
        return this.f8584b.f8627a;
    }
}
