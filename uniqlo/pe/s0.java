package pe;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzadg;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class s0 extends r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f27442a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qe.t0 f27443b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f27444c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f27445d;

    public s0(FirebaseAuth firebaseAuth, p pVar, qe.t0 t0Var, r rVar) {
        this.f27442a = pVar;
        this.f27443b = t0Var;
        this.f27444c = rVar;
        this.f27445d = firebaseAuth;
    }

    @Override // pe.r
    public final void onCodeAutoRetrievalTimeOut(String str) {
        this.f27444c.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // pe.r
    public final void onCodeSent(String str, q qVar) {
        this.f27444c.onCodeSent(str, qVar);
    }

    @Override // pe.r
    public final void onVerificationCompleted(o oVar) {
        this.f27444c.onVerificationCompleted(oVar);
    }

    @Override // pe.r
    public final void onVerificationFailed(FirebaseException firebaseException) {
        boolean zza = zzadg.zza(firebaseException);
        p pVar = this.f27442a;
        if (zza) {
            pVar.h = true;
            Log.d("FirebaseAuth", "Re-triggering phone verification with Recaptcha flow forced for phone number " + pVar.f27428e);
            FirebaseAuth.f(pVar);
            return;
        }
        qe.t0 t0Var = this.f27443b;
        boolean isEmpty = TextUtils.isEmpty(t0Var.b());
        r rVar = this.f27444c;
        if (!isEmpty) {
            if (zzadg.zzb(firebaseException) && this.f27445d.g().c() && TextUtils.isEmpty(t0Var.a())) {
                pVar.f27431i = true;
                Log.d("FirebaseAuth", "Re-triggering phone verification with non-reCAPTCHA Enterprise flow for phone number " + pVar.f27428e);
                FirebaseAuth.f(pVar);
                return;
            }
            Log.d("FirebaseAuth", "Invoking original failure callbacks after reCAPTCHA Enterprise + phone verification failure for " + pVar.f27428e + ", error - " + firebaseException.getMessage());
            rVar.onVerificationFailed(firebaseException);
            return;
        }
        Log.d("FirebaseAuth", "Invoking original failure callbacks after phone verification failure for " + pVar.f27428e + ", error - " + firebaseException.getMessage());
        rVar.onVerificationFailed(firebaseException);
    }
}
