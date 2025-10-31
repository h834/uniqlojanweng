package pe;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public abstract class r {
    private static final ib.a zza = new ib.a("PhoneAuthProvider", new String[0]);

    public void onCodeAutoRetrievalTimeOut(@NonNull String str) {
        ib.a aVar = zza;
        Log.i(aVar.f16976a, aVar.d("Sms auto retrieval timed-out.", new Object[0]));
    }

    public abstract void onVerificationCompleted(@NonNull o oVar);

    public abstract void onVerificationFailed(@NonNull FirebaseException firebaseException);

    public void onCodeSent(@NonNull String str, @NonNull q qVar) {
    }
}
