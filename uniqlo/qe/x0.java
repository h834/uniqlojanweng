package qe;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.p002firebaseauthapi.zzahr;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class x0 {
    @NonNull
    public static zzahr a(pe.c cVar, String str) {
        com.google.android.gms.common.internal.r.j(cVar);
        if (pe.i.class.isAssignableFrom(cVar.getClass())) {
            pe.i iVar = (pe.i) cVar;
            return new zzahr(iVar.f27410a, iVar.f27411b, "google.com", null, null, null, str, null, null);
        }
        if (pe.e.class.isAssignableFrom(cVar.getClass())) {
            return new zzahr(null, ((pe.e) cVar).f27404a, "facebook.com", null, null, null, str, null, null);
        }
        if (pe.x.class.isAssignableFrom(cVar.getClass())) {
            pe.x xVar = (pe.x) cVar;
            return new zzahr(null, xVar.f27456a, "twitter.com", null, xVar.f27457b, null, str, null, null);
        }
        if (pe.h.class.isAssignableFrom(cVar.getClass())) {
            return new zzahr(null, ((pe.h) cVar).f27409a, "github.com", null, null, null, str, null, null);
        }
        if (pe.u.class.isAssignableFrom(cVar.getClass())) {
            return new zzahr(null, null, "playgames.google.com", null, null, ((pe.u) cVar).f27451a, str, null, null);
        }
        if (pe.o0.class.isAssignableFrom(cVar.getClass())) {
            pe.o0 o0Var = (pe.o0) cVar;
            zzahr zzahrVar = o0Var.f27420d;
            if (zzahrVar == null) {
                return new zzahr(o0Var.f27418b, o0Var.f27419c, o0Var.f27417a, null, o0Var.f27422f, null, str, o0Var.f27421e, o0Var.f27423i);
            }
            return zzahrVar;
        }
        throw new IllegalArgumentException("Unsupported credential type.");
    }
}
