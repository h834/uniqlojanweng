package com.google.android.play.core.integrity;

import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import vd.a0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class af extends a0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ byte[] f9683a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Long f9684b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f9685c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ IntegrityTokenRequest f9686d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ aj f9687e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(aj ajVar, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l10, Parcelable parcelable, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.f9687e = ajVar;
        this.f9683a = bArr;
        this.f9684b = l10;
        this.f9685c = taskCompletionSource2;
        this.f9686d = integrityTokenRequest;
    }

    @Override // vd.a0
    public final void a(Exception exc) {
        if (exc instanceof com.google.android.play.integrity.internal.af) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // vd.a0
    public final void b() {
        vd.z zVar;
        try {
            aj ajVar = this.f9687e;
            ((vd.u) ajVar.f9697a.f33365n).i(aj.a(ajVar, this.f9683a, this.f9684b, null), new ai(this.f9687e, this.f9685c));
        } catch (RemoteException e10) {
            aj ajVar2 = this.f9687e;
            IntegrityTokenRequest integrityTokenRequest = this.f9686d;
            zVar = ajVar2.f9698b;
            zVar.a(e10, "requestIntegrityToken(%s)", integrityTokenRequest);
            this.f9685c.trySetException(new IntegrityServiceException(-100, e10));
        }
    }
}
