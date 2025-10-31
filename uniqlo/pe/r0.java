package pe;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzadn;
import com.google.android.gms.internal.p002firebaseauthapi.zzag;
import com.google.android.gms.internal.p002firebaseauthapi.zzagz;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseAuthMissingActivityForRecaptchaException;
import qe.w0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class r0 implements OnCompleteListener<qe.t0> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f27439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27440b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f27441c;

    public r0(FirebaseAuth firebaseAuth, p pVar, String str) {
        this.f27439a = pVar;
        this.f27440b = str;
        this.f27441c = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<qe.t0> task) {
        boolean z10;
        String str;
        boolean z11;
        boolean isSuccessful = task.isSuccessful();
        p pVar = this.f27439a;
        if (!isSuccessful) {
            Exception exception = task.getException();
            if (exception != null) {
                str = exception.getMessage();
            } else {
                str = "";
            }
            Log.e("FirebaseAuth", "Error while validating application identity: " + str);
            if (exception != null) {
                qe.c cVar = qe.c.f28338b;
                if (!(exception instanceof FirebaseAuthMissingActivityForRecaptchaException) && (!(exception instanceof FirebaseAuthException) || !((FirebaseAuthException) exception).f9854a.endsWith("UNAUTHORIZED_DOMAIN"))) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    FirebaseAuth.c((FirebaseException) exception, pVar, this.f27440b);
                    return;
                }
            }
            Log.e("FirebaseAuth", "Proceeding without any application identifier.");
        }
        qe.t0 result = task.getResult();
        FirebaseAuth firebaseAuth = this.f27441c;
        firebaseAuth.getClass();
        long longValue = pVar.f27425b.longValue();
        if (longValue >= 0 && longValue <= 120) {
            String str2 = pVar.f27428e;
            com.google.android.gms.common.internal.r.f(str2);
            String b9 = result.b();
            String a10 = result.a();
            String c10 = result.c();
            if (zzag.zzc(b9) && firebaseAuth.g() != null && firebaseAuth.g().c()) {
                b9 = "NO_RECAPTCHA";
            }
            if (pVar.f27430g != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            String str3 = firebaseAuth.f9838j;
            fe.f fVar = firebaseAuth.f9830a;
            fVar.a();
            zzagz zzagzVar = new zzagz(str2, longValue, z10, null, str3, c10, a10, b9, zzadn.zza(fVar.f13782a));
            firebaseAuth.f9836g.getClass();
            boolean isEmpty = TextUtils.isEmpty(result.c());
            r rVar = pVar.f27426c;
            if (isEmpty) {
                w0 w0Var = new w0(c10, a10, b9);
                if (!pVar.h) {
                    rVar = new s0(firebaseAuth, pVar, w0Var, rVar);
                }
            }
            firebaseAuth.f9834e.zza(firebaseAuth.f9830a, zzagzVar, rVar, pVar.f27429f, pVar.f27427d);
            return;
        }
        throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
    }
}
