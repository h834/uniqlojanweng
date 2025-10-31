package qe;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzadg;
import com.google.android.gms.internal.p002firebaseauthapi.zzaep;
import com.google.android.gms.internal.p002firebaseauthapi.zzagh;
import com.google.android.gms.internal.p002firebaseauthapi.zzal;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthMissingActivityForRecaptchaException;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f28338b = new c();

    /* renamed from: a, reason: collision with root package name */
    public String f28339a;

    public static void a(FirebaseAuth firebaseAuth, Activity activity, TaskCompletionSource taskCompletionSource) {
        Task task;
        if (activity == null) {
            taskCompletionSource.setException(new FirebaseAuthMissingActivityForRecaptchaException());
            return;
        }
        fe.f fVar = firebaseAuth.f9830a;
        fVar.a();
        zzal<String> zzalVar = a0.f28329c;
        Context context = fVar.f13782a;
        com.google.android.gms.common.internal.r.j(context);
        boolean z10 = false;
        SharedPreferences.Editor edit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        fe.f fVar2 = firebaseAuth.f9830a;
        fVar2.a();
        edit.putString("firebaseAppName", fVar2.f13783b);
        edit.commit();
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (s.f28433c == null) {
            s.f28433c = new s();
        }
        s sVar = s.f28433c;
        if (!sVar.f28434a) {
            v vVar = new v(sVar, activity, taskCompletionSource2);
            sVar.f28435b = vVar;
            z1.a.a(activity).b(vVar, new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT"));
            z10 = true;
            sVar.f28434a = true;
        }
        if (!z10) {
            task = Tasks.forException(zzadg.zza(new Status(17057, "reCAPTCHA flow already in progress", null, null)));
        } else {
            new zzaep(firebaseAuth, activity).zza();
            task = taskCompletionSource2.getTask();
        }
        task.addOnSuccessListener(new u0(taskCompletionSource)).addOnFailureListener(new r0(taskCompletionSource));
    }

    public final void b(final FirebaseAuth firebaseAuth, String str, final Activity activity, boolean z10, boolean z11, final o0 o0Var, final TaskCompletionSource<t0> taskCompletionSource) {
        Task<zzagh> zza;
        if (z10 && !z11) {
            fe.f fVar = firebaseAuth.f9830a;
            fVar.a();
            IntegrityManager create = IntegrityManagerFactory.create(fVar.f13782a);
            if (!TextUtils.isEmpty(this.f28339a)) {
                zza = Tasks.forResult(new zzagh(this.f28339a));
            } else {
                zza = firebaseAuth.f9834e.zza();
            }
            zza.continueWithTask(firebaseAuth.f9850w, new s0(this, str, create)).addOnCompleteListener(new OnCompleteListener(taskCompletionSource, firebaseAuth, o0Var, activity) { // from class: qe.u

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ TaskCompletionSource f28440b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ FirebaseAuth f28441c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Activity f28442d;

                {
                    this.f28442d = activity;
                }

                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    boolean z12;
                    String message;
                    c.this.getClass();
                    if (task.isSuccessful() && task.getResult() != null && !TextUtils.isEmpty(((IntegrityTokenResponse) task.getResult()).token())) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    TaskCompletionSource taskCompletionSource2 = this.f28440b;
                    if (z12) {
                        taskCompletionSource2.setResult(new w0(null, ((IntegrityTokenResponse) task.getResult()).token(), null));
                        return;
                    }
                    if (task.getException() == null) {
                        message = "";
                    } else {
                        message = task.getException().getMessage();
                    }
                    Log.e("c", "Play Integrity Token fetch failed, falling back to Recaptcha" + message);
                    c.a(this.f28441c, this.f28442d, taskCompletionSource2);
                }
            });
            return;
        }
        a(firebaseAuth, activity, taskCompletionSource);
    }
}
