package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
final class as extends vd.x {

    /* renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f9715a;

    /* renamed from: b, reason: collision with root package name */
    final vd.d f9716b;

    /* renamed from: c, reason: collision with root package name */
    private final vd.z f9717c = new vd.z("RequestDialogCallbackImpl");

    /* renamed from: d, reason: collision with root package name */
    private final String f9718d;

    /* renamed from: e, reason: collision with root package name */
    private final k f9719e;

    /* renamed from: f, reason: collision with root package name */
    private final Activity f9720f;

    public as(Context context, k kVar, Activity activity, TaskCompletionSource taskCompletionSource, vd.d dVar) {
        this.f9718d = context.getPackageName();
        this.f9719e = kVar;
        this.f9715a = taskCompletionSource;
        this.f9720f = activity;
        this.f9716b = dVar;
    }

    @Override // vd.y
    public final void b(Bundle bundle) {
        this.f9716b.d(this.f9715a);
        this.f9717c.b("onRequestDialog(%s)", this.f9718d);
        ApiException a10 = this.f9719e.a(bundle);
        if (a10 != null) {
            this.f9715a.trySetException(a10);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            vd.z zVar = this.f9717c;
            Object[] objArr = {this.f9718d};
            zVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", vd.z.c(zVar.f33377a, "onRequestDialog(%s): got null dialog intent", objArr));
            }
            this.f9715a.trySetResult(0);
            return;
        }
        Intent intent = new Intent(this.f9720f, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(536870912);
        intent.putExtra("result_receiver", new ar(this, this.f9716b.a()));
        vd.z zVar2 = this.f9717c;
        Object[] objArr2 = new Object[0];
        zVar2.getClass();
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", vd.z.c(zVar2.f33377a, "Starting dialog intent...", objArr2));
        }
        this.f9720f.startActivityForResult(intent, 0);
    }
}
