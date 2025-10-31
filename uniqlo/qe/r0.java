package qe;

import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.internal.GenericIdpActivity;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class r0 implements OnFailureListener, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28431a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f28432b;

    public /* synthetic */ r0(Object obj, int i10) {
        this.f28431a = i10;
        this.f28432b = obj;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@NonNull Exception exc) {
        c cVar = c.f28338b;
        Log.e("c", String.format("Failed to get reCAPTCHA token with error [%s]- calling backend without app verification", exc.getMessage()));
        boolean z10 = exc instanceof FirebaseAuthException;
        Object obj = this.f28432b;
        if (z10 && ((FirebaseAuthException) exc).f9854a.endsWith("UNAUTHORIZED_DOMAIN")) {
            ((TaskCompletionSource) obj).setException(exc);
        } else {
            ((TaskCompletionSource) obj).setResult(new w0(null, null, null));
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i10 = this.f28431a;
        Object obj = this.f28432b;
        switch (i10) {
            case 2:
                o0 o0Var = GenericIdpActivity.f9871c;
                Uri.Builder buildUpon = ((Uri) obj).buildUpon();
                if (task.isSuccessful()) {
                    ne.a aVar = (ne.a) task.getResult();
                    if (aVar.a() != null) {
                        Log.w("GenericIdpActivity", "Error getting App Check token; using placeholder token instead. Error: ".concat(String.valueOf(aVar.a())));
                    }
                    buildUpon.fragment("fac=" + aVar.b());
                } else {
                    Log.e("GenericIdpActivity", "Unexpected error getting App Check token: " + task.getException().getMessage());
                }
                return buildUpon.build();
            default:
                d0 d0Var = (d0) obj;
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    com.google.android.gms.common.internal.r.j(exception);
                    Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + exception.getMessage() + "\n\n Failing open with a fake token.");
                    return d0Var.b("NO_RECAPTCHA");
                }
                return d0Var.b((String) task.getResult());
        }
    }

    public r0(TaskCompletionSource taskCompletionSource) {
        this.f28431a = 0;
        this.f28432b = taskCompletionSource;
    }
}
