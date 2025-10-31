package com.google.android.play.core.integrity;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class bf extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f9738a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f9739b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f9740c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf(bn bnVar, TaskCompletionSource taskCompletionSource, int i10, long j10, TaskCompletionSource taskCompletionSource2) {
        super(bnVar, taskCompletionSource);
        this.f9740c = bnVar;
        this.f9738a = j10;
        this.f9739b = taskCompletionSource2;
    }

    @Override // vd.a0
    public final void b() {
        vd.z zVar;
        if (!bn.k(this.f9740c)) {
            try {
                bn bnVar = this.f9740c;
                ((vd.p) bnVar.f9760a.f33365n).A(bn.b(bnVar, this.f9738a, 0), new bl(this.f9740c, this.f9739b));
                return;
            } catch (RemoteException e10) {
                bn bnVar2 = this.f9740c;
                long j10 = this.f9738a;
                zVar = bnVar2.f9761b;
                zVar.a(e10, "warmUpIntegrityToken(%s)", Long.valueOf(j10));
                this.f9739b.trySetException(new StandardIntegrityException(-100, e10));
                return;
            }
        }
        super.a(new StandardIntegrityException(-2, null));
    }
}
