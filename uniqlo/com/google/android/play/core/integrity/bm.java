package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.TaskCompletionSource;
import vd.a0;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
abstract class bm extends a0 {

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ bn f9759f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
        this.f9759f = bnVar;
    }

    @Override // vd.a0
    public final void a(Exception exc) {
        if (!(exc instanceof com.google.android.play.integrity.internal.af)) {
            super.a(exc);
        } else if (bn.k(this.f9759f)) {
            super.a(new StandardIntegrityException(-2, exc));
        } else {
            super.a(new StandardIntegrityException(-9, exc));
        }
    }
}
