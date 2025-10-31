package pe;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.firebase.auth.FirebaseAuth;
import qe.v0;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class t0 implements qe.t, v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f27450a;

    public t0(FirebaseAuth firebaseAuth) {
        this.f27450a = firebaseAuth;
    }

    @Override // qe.v0
    public final void a(zzagl zzaglVar, f fVar) {
        FirebaseAuth firebaseAuth = this.f27450a;
        firebaseAuth.getClass();
        FirebaseAuth.e(firebaseAuth, fVar, zzaglVar, true, true);
    }

    @Override // qe.t
    public final void zza(Status status) {
        int i10 = status.f8490a;
        if (i10 == 17011 || i10 == 17021 || i10 == 17005) {
            this.f27450a.b();
        }
    }
}
