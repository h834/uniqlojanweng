package com.google.android.play.core.integrity;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class bg extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f9741a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f9742b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f9743c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f9744d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ bn f9745e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(bn bnVar, TaskCompletionSource taskCompletionSource, int i10, String str, long j10, long j11, TaskCompletionSource taskCompletionSource2) {
        super(bnVar, taskCompletionSource);
        this.f9745e = bnVar;
        this.f9741a = str;
        this.f9742b = j10;
        this.f9743c = j11;
        this.f9744d = taskCompletionSource2;
    }

    @Override // vd.a0
    public final void b() {
        vd.z zVar;
        if (!bn.k(this.f9745e)) {
            try {
                bn bnVar = this.f9745e;
                ((vd.p) bnVar.f9760a.f33365n).G(bn.a(bnVar, this.f9741a, this.f9742b, this.f9743c, 0), new bk(this.f9745e, this.f9744d, this.f9742b));
                return;
            } catch (RemoteException e10) {
                bn bnVar2 = this.f9745e;
                String str = this.f9741a;
                zVar = bnVar2.f9761b;
                zVar.a(e10, "requestExpressIntegrityToken(%s, %s)", str, Long.valueOf(this.f9742b));
                this.f9744d.trySetException(new StandardIntegrityException(-100, e10));
                return;
            }
        }
        super.a(new StandardIntegrityException(-2, null));
    }
}
