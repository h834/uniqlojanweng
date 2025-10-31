package qe;

import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzadg;
import com.google.android.gms.internal.p002firebaseauthapi.zzagm;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public abstract class d0<T> {
    public final Task a(final FirebaseAuth firebaseAuth, final String str, final RecaptchaAction recaptchaAction) {
        boolean z10;
        final r0 r0Var = new r0(this, 3);
        f0 g4 = firebaseAuth.g();
        if (g4 != null) {
            synchronized (g4.f28351a) {
                zzagm zzagmVar = g4.f28353c;
                if (zzagmVar != null && zzagmVar.zzc("EMAIL_PASSWORD_PROVIDER")) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                Task<String> b9 = g4.b(str, Boolean.FALSE, recaptchaAction);
                return b9.continueWithTask(r0Var).continueWithTask(new e0(r0Var, recaptchaAction, g4, str));
            }
        }
        return b(null).continueWithTask(new Continuation() { // from class: qe.c0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                RecaptchaAction recaptchaAction2 = RecaptchaAction.this;
                FirebaseAuth firebaseAuth2 = firebaseAuth;
                String str2 = str;
                Continuation<String, Task<TContinuationResult>> continuation = r0Var;
                if (task.isSuccessful()) {
                    return Tasks.forResult(task.getResult());
                }
                Exception exception = task.getException();
                com.google.android.gms.common.internal.r.j(exception);
                if (zzadg.zzd(exception)) {
                    if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
                        Log.i("RecaptchaCallWrapper", "Falling back to recaptcha enterprise flow for action ".concat(String.valueOf(recaptchaAction2)));
                    }
                    if (firebaseAuth2.g() == null) {
                        f0 f0Var = new f0(firebaseAuth2.f9830a, firebaseAuth2);
                        synchronized (firebaseAuth2) {
                            firebaseAuth2.f9839k = f0Var;
                        }
                    }
                    f0 g10 = firebaseAuth2.g();
                    return g10.b(str2, Boolean.FALSE, recaptchaAction2).continueWithTask(continuation).continueWithTask(new e0(continuation, recaptchaAction2, g10, str2));
                }
                Log.e("RecaptchaCallWrapper", "Initial task failed for action " + String.valueOf(recaptchaAction2) + "with exception - " + exception.getMessage());
                return Tasks.forException(exception);
            }
        });
    }

    public abstract Task<T> b(String str);
}
