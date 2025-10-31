package qe;

import com.google.android.gms.internal.p002firebaseauthapi.zzag;
import com.google.android.gms.internal.p002firebaseauthapi.zzagm;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f28351a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f28352b;

    /* renamed from: c, reason: collision with root package name */
    public zzagm f28353c;

    /* renamed from: d, reason: collision with root package name */
    public final fe.f f28354d;

    /* renamed from: e, reason: collision with root package name */
    public final FirebaseAuth f28355e;

    /* renamed from: f, reason: collision with root package name */
    public final yb.e0 f28356f;

    public f0(fe.f fVar, FirebaseAuth firebaseAuth) {
        yb.e0 e0Var = new yb.e0(23);
        this.f28351a = new Object();
        this.f28352b = new HashMap();
        this.f28354d = fVar;
        this.f28355e = firebaseAuth;
        this.f28356f = e0Var;
    }

    public final Task<RecaptchaTasksClient> a(String str, Boolean bool) {
        Task<RecaptchaTasksClient> task;
        if (zzag.zzc(str)) {
            str = "*";
        }
        if (!bool.booleanValue()) {
            synchronized (this.f28351a) {
                task = (Task) this.f28352b.get(str);
            }
            if (task != null) {
                return task;
            }
        }
        FirebaseAuth firebaseAuth = this.f28355e;
        return firebaseAuth.f9834e.zza(firebaseAuth.f9838j, "RECAPTCHA_ENTERPRISE").continueWithTask(new h0(this, str));
    }

    public final Task<String> b(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        Task<RecaptchaTasksClient> task;
        if (zzag.zzc(str)) {
            str = "*";
        }
        synchronized (this.f28351a) {
            task = (Task) this.f28352b.get(str);
        }
        if (bool.booleanValue() || task == null) {
            task = a(str, bool);
        }
        return task.continueWithTask(new g0(recaptchaAction));
    }

    public final boolean c() {
        String zzb;
        zzagm zzagmVar = this.f28353c;
        if (zzagmVar == null || (zzb = zzagmVar.zzb("PHONE_PROVIDER")) == null) {
            return false;
        }
        return zzb.equals("AUDIT");
    }
}
