package qe;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzadg;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class v extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<Activity> f28444a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource<String> f28445b;

    public v(s sVar, Activity activity, TaskCompletionSource<String> taskCompletionSource) {
        this.f28444a = new WeakReference<>(activity);
        this.f28445b = taskCompletionSource;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Activity activity = this.f28444a.get();
        TaskCompletionSource<String> taskCompletionSource = this.f28445b;
        if (activity == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            taskCompletionSource.setException(zzadg.zza(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details", null, null)));
            s.a(context);
            return;
        }
        if (intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
            if ("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(stringExtra)) {
                taskCompletionSource.setResult(intent.getStringExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN"));
                s.a(context);
                return;
            } else {
                taskCompletionSource.setException(zzadg.zza(p.a("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
                return;
            }
        }
        HashMap hashMap = m0.f28409a;
        if (intent.hasExtra("com.google.firebase.auth.internal.STATUS")) {
            com.google.android.gms.common.internal.r.b(intent.hasExtra("com.google.firebase.auth.internal.STATUS"));
            taskCompletionSource.setException(zzadg.zza((Status) gb.d.a(intent, "com.google.firebase.auth.internal.STATUS", Status.CREATOR)));
            s.a(context);
        } else if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
            taskCompletionSource.setException(zzadg.zza(p.a("WEB_CONTEXT_CANCELED")));
            s.a(context);
        }
    }
}
