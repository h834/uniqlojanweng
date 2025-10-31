package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import vd.f0;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
final class aj {

    /* renamed from: a, reason: collision with root package name */
    final vd.d f9697a;

    /* renamed from: b, reason: collision with root package name */
    private final vd.z f9698b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9699c;

    /* renamed from: d, reason: collision with root package name */
    private final at f9700d;

    /* renamed from: e, reason: collision with root package name */
    private final k f9701e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aj(Context context, vd.z zVar, at atVar, k kVar) {
        boolean z10;
        this.f9699c = context.getPackageName();
        this.f9698b = zVar;
        this.f9700d = atVar;
        this.f9701e = kVar;
        vd.z zVar2 = vd.e.f33367a;
        if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
            if (vd.e.a(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                z10 = true;
                if (z10) {
                    Object[] objArr = new Object[0];
                    zVar.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", vd.z.c(zVar.f33377a, "Phonesky is not installed.", objArr));
                    }
                    this.f9697a = null;
                    return;
                }
                this.f9697a = new vd.d(context, zVar, "IntegrityService", ak.f9702a, new f0() { // from class: com.google.android.play.core.integrity.ae
                    @Override // vd.f0
                    public final Object a(IBinder iBinder) {
                        int i10 = vd.t.f33376g;
                        if (iBinder == null) {
                            return null;
                        }
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
                        if (queryLocalInterface instanceof vd.u) {
                            return (vd.u) queryLocalInterface;
                        }
                        return new vd.s(iBinder);
                    }
                });
                return;
            }
        }
        z10 = false;
        if (z10) {
        }
    }

    public static Bundle a(aj ajVar, byte[] bArr, Long l10, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", ajVar.f9699c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l10 != null) {
            bundle.putLong("cloud.prj", l10.longValue());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vd.l(3, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(aj.t.d(arrayList)));
        return bundle;
    }

    public final Task b(Activity activity, Bundle bundle) {
        if (this.f9697a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        int i10 = bundle.getInt("dialog.intent.type");
        this.f9698b.b("requestAndShowDialog(%s, %s)", this.f9699c, Integer.valueOf(i10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f9697a.c(new ag(this, taskCompletionSource, bundle, activity, taskCompletionSource, i10), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f9697a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        try {
            byte[] decode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long cloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            if (integrityTokenRequest instanceof ao) {
            }
            this.f9698b.b("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f9697a.c(new af(this, taskCompletionSource, decode, cloudProjectNumber, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e10) {
            return Tasks.forException(new IntegrityServiceException(-13, e10));
        }
    }
}
