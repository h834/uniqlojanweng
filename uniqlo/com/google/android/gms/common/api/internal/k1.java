package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class k1 extends e1 {

    /* renamed from: c, reason: collision with root package name */
    public final j.a f8588c;

    public k1(j.a aVar, TaskCompletionSource taskCompletionSource) {
        super(4, taskCompletionSource);
        this.f8588c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final boolean f(g0 g0Var) {
        r0 r0Var = (r0) g0Var.f8559f.get(this.f8588c);
        if (r0Var != null && r0Var.f8623a.f8592c) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final fb.d[] g(g0 g0Var) {
        r0 r0Var = (r0) g0Var.f8559f.get(this.f8588c);
        if (r0Var == null) {
            return null;
        }
        return r0Var.f8623a.f8591b;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void h(g0 g0Var) {
        r0 r0Var = (r0) g0Var.f8559f.remove(this.f8588c);
        TaskCompletionSource taskCompletionSource = this.f8528b;
        if (r0Var != null) {
            ((u0) r0Var.f8624b).f8645b.f8604b.accept(g0Var.f8555b, taskCompletionSource);
            j jVar = r0Var.f8623a.f8590a;
            jVar.f8574b = null;
            jVar.f8575c = null;
            return;
        }
        taskCompletionSource.trySetResult(Boolean.FALSE);
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final /* bridge */ /* synthetic */ void d(@NonNull x xVar, boolean z10) {
    }
}
