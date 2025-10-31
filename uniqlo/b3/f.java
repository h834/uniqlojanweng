package b3;

/* compiled from: CeaUtil.java */
/* loaded from: classes.dex */
public final class f {
    public static void a(long j10, d2.q qVar, f0[] f0VarArr) {
        int i10;
        int i11;
        boolean z10;
        while (true) {
            boolean z11 = true;
            if (qVar.f11345c - qVar.f11344b > 1) {
                int i12 = 0;
                while (true) {
                    if (qVar.f11345c - qVar.f11344b == 0) {
                        i10 = -1;
                        break;
                    }
                    int v4 = qVar.v();
                    i12 += v4;
                    if (v4 != 255) {
                        i10 = i12;
                        break;
                    }
                }
                int i13 = 0;
                while (true) {
                    if (qVar.f11345c - qVar.f11344b == 0) {
                        i13 = -1;
                        break;
                    }
                    int v10 = qVar.v();
                    i13 += v10;
                    if (v10 != 255) {
                        break;
                    }
                }
                int i14 = qVar.f11344b;
                int i15 = i14 + i13;
                if (i13 != -1 && i13 <= qVar.f11345c - i14) {
                    if (i10 == 4 && i13 >= 8) {
                        int v11 = qVar.v();
                        int A = qVar.A();
                        if (A == 49) {
                            i11 = qVar.f();
                        } else {
                            i11 = 0;
                        }
                        int v12 = qVar.v();
                        if (A == 47) {
                            qVar.H(1);
                        }
                        if (v11 == 181 && ((A == 49 || A == 47) && v12 == 3)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (A == 49) {
                            if (i11 != 1195456820) {
                                z11 = false;
                            }
                            z10 &= z11;
                        }
                        if (z10) {
                            b(j10, qVar, f0VarArr);
                        }
                    }
                } else {
                    d2.k.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i15 = qVar.f11345c;
                }
                qVar.G(i15);
            } else {
                return;
            }
        }
    }

    public static void b(long j10, d2.q qVar, f0[] f0VarArr) {
        boolean z10;
        int v4 = qVar.v();
        if ((v4 & 64) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return;
        }
        qVar.H(1);
        int i10 = (v4 & 31) * 3;
        int i11 = qVar.f11344b;
        for (f0 f0Var : f0VarArr) {
            qVar.G(i11);
            f0Var.a(i10, qVar);
            if (j10 != -9223372036854775807L) {
                f0Var.b(j10, 1, i10, 0, null);
            }
        }
    }
}
