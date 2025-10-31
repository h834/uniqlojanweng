package r9;

import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.FirebaseException;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.FirebaseTooManyRequestsException;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class j0 extends pe.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f29538a;

    public j0(w wVar) {
        this.f29538a = wVar;
    }

    @Override // pe.r
    public final void onCodeSent(@NotNull String id2, @NotNull pe.q forceResendingToken) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(forceResendingToken, "forceResendingToken");
        vt.a.f33658a.a(a0.a.k("onCodeSent ", id2), new Object[0]);
        w wVar = this.f29538a;
        wVar.L.c(y9.g.f36739a);
        wVar.f29587x.s(1);
        wVar.z(forceResendingToken);
        wVar.f29588y.s(id2);
    }

    @Override // pe.r
    public final void onVerificationCompleted(@NotNull pe.o phoneAuthCredential) {
        Intrinsics.checkNotNullParameter(phoneAuthCredential, "phoneAuthCredential");
        vt.a.f33658a.a("onVerificationCompleted " + phoneAuthCredential, new Object[0]);
    }

    @Override // pe.r
    public final void onVerificationFailed(@NotNull FirebaseException e10) {
        a aVar;
        Intrinsics.checkNotNullParameter(e10, "e");
        vt.a.f33658a.a("onVerificationFailed " + e10, new Object[0]);
        boolean z10 = e10 instanceof FirebaseNetworkException;
        w wVar = this.f29538a;
        if (!z10) {
            if (e10 instanceof FirebaseAuthInvalidCredentialsException) {
                aVar = a.FirebaseAuthInvalidCredentialsException;
            } else if (e10 instanceof FirebaseAuthException) {
                aVar = a.FirebaseAuthException;
            } else if (e10 instanceof FirebaseTooManyRequestsException) {
                aVar = a.FirebaseTooManyRequestsException;
            } else if (e10 instanceof FirebaseApiNotAvailableException) {
                aVar = a.FirebaseApiNotAvailableException;
            } else {
                aVar = a.Others;
            }
            wVar.z(null);
            wVar.M.c(new Pair<>(aVar, new Exception(e10)));
            return;
        }
        wVar.N.c(y9.g.f36739a);
    }
}
