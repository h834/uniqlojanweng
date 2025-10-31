package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import vd.a0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class ag extends a0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f9688a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f9689b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f9690c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f9691d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ aj f9692e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(aj ajVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i10) {
        super(taskCompletionSource);
        this.f9692e = ajVar;
        this.f9688a = bundle;
        this.f9689b = activity;
        this.f9690c = taskCompletionSource2;
        this.f9691d = i10;
    }

    @Override // vd.a0
    public final void b() {
        vd.z zVar;
        at atVar;
        try {
            aj ajVar = this.f9692e;
            vd.u uVar = (vd.u) ajVar.f9697a.f33365n;
            Bundle bundle = this.f9688a;
            atVar = ajVar.f9700d;
            uVar.a(bundle, atVar.a(this.f9689b, this.f9690c, ajVar.f9697a));
        } catch (RemoteException e10) {
            aj ajVar2 = this.f9692e;
            int i10 = this.f9691d;
            zVar = ajVar2.f9698b;
            zVar.a(e10, "requestAndShowDialog(%s)", Integer.valueOf(i10));
            this.f9690c.trySetException(new IntegrityServiceException(-100, e10));
        }
    }
}
