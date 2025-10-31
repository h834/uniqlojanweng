package qe;

import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzadg;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class e0 implements Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28344a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f28345b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecaptchaAction f28346c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f28347d;

    public e0(Continuation continuation, RecaptchaAction recaptchaAction, f0 f0Var, String str) {
        this.f28344a = str;
        this.f28345b = f0Var;
        this.f28346c = recaptchaAction;
        this.f28347d = continuation;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            com.google.android.gms.common.internal.r.j(exception);
            if (zzadg.zzc(exception)) {
                boolean isLoggable = Log.isLoggable("RecaptchaCallWrapper", 4);
                String str = this.f28344a;
                if (isLoggable) {
                    Log.i("RecaptchaCallWrapper", "Invalid token - Refreshing Recaptcha Enterprise config and fetching new token for tenant " + str);
                }
                return this.f28345b.b(str, Boolean.TRUE, this.f28346c).continueWithTask(this.f28347d);
            }
            return task;
        }
        return task;
    }
}
