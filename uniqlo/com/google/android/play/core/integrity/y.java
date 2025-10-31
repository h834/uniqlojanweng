package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
abstract class y {

    /* renamed from: b, reason: collision with root package name */
    private final String f9805b;

    /* renamed from: c, reason: collision with root package name */
    private final long f9806c;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9808e;

    /* renamed from: a, reason: collision with root package name */
    private final vd.z f9804a = new vd.z("IntegrityDialogWrapper");

    /* renamed from: d, reason: collision with root package name */
    private final Object f9807d = new Object();

    public y(String str, long j10) {
        this.f9805b = str;
        this.f9806c = j10;
    }

    public final Task a(Activity activity, int i10) {
        synchronized (this.f9807d) {
            if (this.f9808e) {
                return Tasks.forResult(0);
            }
            this.f9808e = true;
            vd.z zVar = this.f9804a;
            Object[] objArr = {Integer.valueOf(i10)};
            zVar.getClass();
            if (Log.isLoggable("PlayCore", 3)) {
                Log.d("PlayCore", vd.z.c(zVar.f33377a, "checkAndShowDialog(%s)", objArr));
            }
            Bundle bundle = new Bundle();
            bundle.putInt("dialog.intent.type", i10);
            bundle.putString("package.name", this.f9805b);
            bundle.putInt("playcore.integrity.version.major", 1);
            bundle.putInt("playcore.integrity.version.minor", 3);
            bundle.putInt("playcore.integrity.version.patch", 0);
            bundle.putLong("request.token.sid", this.f9806c);
            return b(activity, bundle);
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
