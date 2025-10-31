package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class bh extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f9746a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f9747b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f9748c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f9749d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ bn f9750e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bn bnVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i10) {
        super(bnVar, taskCompletionSource);
        this.f9750e = bnVar;
        this.f9746a = bundle;
        this.f9747b = activity;
        this.f9748c = taskCompletionSource2;
        this.f9749d = i10;
    }

    @Override // vd.a0
    public final void b() {
        vd.z zVar;
        at atVar;
        if (bn.k(this.f9750e)) {
            super.a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.f9750e;
            vd.d dVar = bnVar.f9760a;
            vd.p pVar = (vd.p) dVar.f33365n;
            Bundle bundle = this.f9746a;
            atVar = bnVar.f9764e;
            pVar.a(bundle, atVar.a(this.f9747b, this.f9748c, dVar));
        } catch (RemoteException e10) {
            bn bnVar2 = this.f9750e;
            int i10 = this.f9749d;
            zVar = bnVar2.f9761b;
            zVar.a(e10, "requestAndShowDialog(%s)", Integer.valueOf(i10));
            this.f9748c.trySetException(new StandardIntegrityException(-100, e10));
        }
    }
}
