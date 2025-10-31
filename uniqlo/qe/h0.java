package qe;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzag;
import com.google.android.gms.internal.p002firebaseauthapi.zzagm;
import com.google.android.gms.internal.p002firebaseauthapi.zzx;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.internal.zzbw;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class h0 implements Continuation<zzagm, Task<RecaptchaTasksClient>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28380a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f28381b;

    public h0(f0 f0Var, String str) {
        this.f28380a = str;
        this.f28381b = f0Var;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Task<RecaptchaTasksClient> then(Task<zzagm> task) {
        String str;
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            com.google.android.gms.common.internal.r.j(exception);
            String message = exception.getMessage();
            com.google.android.gms.common.internal.r.j(message);
            return Tasks.forException(new zzbw(message));
        }
        zzagm result = task.getResult();
        String zza = result.zza();
        if (zzag.zzc(zza)) {
            return Tasks.forException(new zzbw(a0.a.k("No Recaptcha Enterprise siteKey configured for tenant/project ", this.f28380a)));
        }
        List<String> zza2 = zzx.zza('/').zza((CharSequence) zza);
        if (zza2.size() != 4) {
            str = null;
        } else {
            str = zza2.get(3);
        }
        if (TextUtils.isEmpty(str)) {
            return Tasks.forException(new Exception(a0.a.k("Invalid siteKey format ", zza)));
        }
        if (Log.isLoggable("RecaptchaHandler", 4)) {
            Log.i("RecaptchaHandler", "Successfully obtained site key for tenant " + this.f28380a);
        }
        f0 f0Var = this.f28381b;
        yb.e0 e0Var = f0Var.f28356f;
        fe.f fVar = f0Var.f28354d;
        fVar.a();
        Application application = (Application) fVar.f13782a;
        e0Var.getClass();
        Task<RecaptchaTasksClient> tasksClient = Recaptcha.getTasksClient(application, str);
        f0 f0Var2 = this.f28381b;
        String str2 = this.f28380a;
        synchronized (f0Var2.f28351a) {
            f0Var2.f28353c = result;
            f0Var2.f28352b.put(str2, tasksClient);
        }
        return tasksClient;
    }
}
