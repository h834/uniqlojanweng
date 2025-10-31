package qe;

import com.google.android.gms.internal.p002firebaseauthapi.zzagv;
import java.io.Serializable;
import java.util.Formatter;
import yb.q3;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28357a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f28358b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f28359c;

    /* renamed from: d, reason: collision with root package name */
    public final Serializable f28360d;

    /* renamed from: e, reason: collision with root package name */
    public Object f28361e;

    public f1(zzagv zzagvVar) {
        int i10 = 0;
        this.f28359c = zzagvVar.zzg() ? zzagvVar.zzc() : zzagvVar.zzb();
        this.f28360d = zzagvVar.zzb();
        Object obj = null;
        if (!zzagvVar.zzh()) {
            this.f28358b = 3;
            this.f28361e = null;
            return;
        }
        String zzd = zzagvVar.zzd();
        zzd.getClass();
        char c10 = 65535;
        switch (zzd.hashCode()) {
            case -1874510116:
                if (zzd.equals("REVERT_SECOND_FACTOR_ADDITION")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1452371317:
                if (zzd.equals("PASSWORD_RESET")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1341836234:
                if (zzd.equals("VERIFY_EMAIL")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1099157829:
                if (zzd.equals("VERIFY_AND_CHANGE_EMAIL")) {
                    c10 = 3;
                    break;
                }
                break;
            case 870738373:
                if (zzd.equals("EMAIL_SIGNIN")) {
                    c10 = 4;
                    break;
                }
                break;
            case 970484929:
                if (zzd.equals("RECOVER_EMAIL")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i10 = 6;
                break;
            case 1:
                break;
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 5;
                break;
            case 4:
                i10 = 4;
                break;
            case 5:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        this.f28358b = i10;
        if (i10 != 4 && i10 != 3) {
            if (zzagvVar.zzf()) {
                obj = new c1(zzagvVar.zzb(), ac.g.H(zzagvVar.zza()));
            } else if (zzagvVar.zzg()) {
                obj = new a1(zzagvVar.zzc(), zzagvVar.zzb());
            } else if (zzagvVar.zze()) {
                obj = new d1(zzagvVar.zzb());
            }
            this.f28361e = obj;
            return;
        }
        this.f28361e = null;
    }

    public final void a(q3 q3Var) {
        sh.m mVar;
        sh.m mVar2;
        boolean z10;
        int i10;
        if (q3Var != null) {
            mi.f fVar = (mi.f) q3Var;
            mi.a aVar = (mi.a) this.f28359c;
            mi.d[] dVarArr = (mi.d[]) fVar.f37226c;
            for (mi.d dVar : dVarArr) {
                if (dVar != null) {
                    dVar.f23216e = (dVar.f23214c / 3) + ((dVar.f23215d / 30) * 3);
                }
            }
            fVar.m(dVarArr, aVar);
            mi.c cVar = (mi.c) fVar.f37225b;
            boolean z11 = fVar.f23221d;
            if (z11) {
                mVar = cVar.f23205b;
            } else {
                mVar = cVar.f23207d;
            }
            if (z11) {
                mVar2 = cVar.f23206c;
            } else {
                mVar2 = cVar.f23208e;
            }
            int g4 = fVar.g((int) mVar2.f30825b);
            int i11 = -1;
            int i12 = 1;
            int i13 = 0;
            for (int g10 = fVar.g((int) mVar.f30825b); g10 < g4; g10++) {
                mi.d dVar2 = dVarArr[g10];
                if (dVar2 != null) {
                    int i14 = dVar2.f23216e;
                    int i15 = i14 - i11;
                    if (i15 == 0) {
                        i13++;
                    } else {
                        if (i15 == 1) {
                            int max = Math.max(i12, i13);
                            i10 = dVar2.f23216e;
                            i12 = max;
                        } else if (i15 >= 0 && i14 < aVar.f23202e && i15 <= g10) {
                            if (i12 > 2) {
                                i15 *= i12 - 2;
                            }
                            if (i15 >= g10) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            for (int i16 = 1; i16 <= i15 && !z10; i16++) {
                                if (dVarArr[g10 - i16] != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            }
                            if (z10) {
                                dVarArr[g10] = null;
                            } else {
                                i10 = dVar2.f23216e;
                            }
                        } else {
                            dVarArr[g10] = null;
                        }
                        i11 = i10;
                        i13 = 1;
                    }
                }
            }
        }
    }

    public final String toString() {
        switch (this.f28357a) {
            case 1:
                Object obj = this.f28360d;
                q3[] q3VarArr = (q3[]) obj;
                q3 q3Var = q3VarArr[0];
                int i10 = this.f28358b;
                if (q3Var == null) {
                    q3Var = q3VarArr[i10 + 1];
                }
                Formatter formatter = new Formatter();
                for (int i11 = 0; i11 < ((mi.d[]) q3Var.f37226c).length; i11++) {
                    try {
                        formatter.format("CW %3d:", Integer.valueOf(i11));
                        for (int i12 = 0; i12 < i10 + 2; i12++) {
                            if (((q3[]) obj)[i12] == null) {
                                formatter.format("    |   ", new Object[0]);
                            } else {
                                mi.d dVar = ((mi.d[]) ((q3[]) obj)[i12].f37226c)[i11];
                                if (dVar == null) {
                                    formatter.format("    |   ", new Object[0]);
                                } else {
                                    formatter.format(" %3d|%3d", Integer.valueOf(dVar.f23216e), Integer.valueOf(dVar.f23215d));
                                }
                            }
                        }
                        formatter.format("%n", new Object[0]);
                    } finally {
                    }
                }
                String formatter2 = formatter.toString();
                formatter.close();
                return formatter2;
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [yb.q3[], java.io.Serializable] */
    public f1(mi.a aVar, mi.c cVar) {
        this.f28359c = aVar;
        int i10 = aVar.f23198a;
        this.f28358b = i10;
        this.f28361e = cVar;
        this.f28360d = new q3[i10 + 2];
    }
}
