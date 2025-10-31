package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class i1 extends e1 {

    /* renamed from: c, reason: collision with root package name */
    public final r0 f8572c;

    public i1(r0 r0Var, TaskCompletionSource taskCompletionSource) {
        super(3, taskCompletionSource);
        this.f8572c = r0Var;
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final boolean f(g0 g0Var) {
        return this.f8572c.f8623a.f8592c;
    }

    @Override // com.google.android.gms.common.api.internal.m0
    public final fb.d[] g(g0 g0Var) {
        return this.f8572c.f8623a.f8591b;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void h(g0 g0Var) {
        n nVar = this.f8572c.f8623a;
        a.f fVar = g0Var.f8555b;
        TaskCompletionSource taskCompletionSource = this.f8528b;
        ((t0) nVar).f8639e.f8603a.accept(fVar, taskCompletionSource);
        j.a aVar = this.f8572c.f8623a.f8590a.f8575c;
        if (aVar != null) {
            g0Var.f8559f.put(aVar, this.f8572c);
        }
    }

    @Override // com.google.android.gms.common.api.internal.l1
    public final /* bridge */ /* synthetic */ void d(@NonNull x xVar, boolean z10) {
    }
}
