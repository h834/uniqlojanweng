package d4;

import b3.e;
import com.facebook.stetho.websocket.CloseCodes;

/* compiled from: PsBinarySearchSeeker.java */
/* loaded from: classes.dex */
public final class u extends b3.e {

    /* compiled from: PsBinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static final class a implements e.f {

        /* renamed from: a, reason: collision with root package name */
        public final d2.v f11712a;

        /* renamed from: b, reason: collision with root package name */
        public final d2.q f11713b = new d2.q();

        public a(d2.v vVar) {
            this.f11712a = vVar;
        }

        @Override // b3.e.f
        public final e.C0071e a(b3.o oVar, long j10) {
            int d5;
            long position = oVar.getPosition();
            int min = (int) Math.min(20000L, oVar.getLength() - position);
            d2.q qVar = this.f11713b;
            qVar.D(min);
            oVar.l(qVar.f11343a, 0, min);
            int i10 = -1;
            int i11 = -1;
            long j11 = -9223372036854775807L;
            while (true) {
                int i12 = qVar.f11345c;
                int i13 = qVar.f11344b;
                if (i12 - i13 >= 4) {
                    if (u.d(qVar.f11343a, i13) != 442) {
                        qVar.H(1);
                    } else {
                        qVar.H(4);
                        long c10 = v.c(qVar);
                        if (c10 != -9223372036854775807L) {
                            long b9 = this.f11712a.b(c10);
                            if (b9 > j10) {
                                if (j11 == -9223372036854775807L) {
                                    return new e.C0071e(b9, -1, position);
                                }
                                return e.C0071e.a(position + i11);
                            }
                            if (100000 + b9 > j10) {
                                return e.C0071e.a(position + qVar.f11344b);
                            }
                            i11 = qVar.f11344b;
                            j11 = b9;
                        }
                        int i14 = qVar.f11345c;
                        if (i14 - qVar.f11344b < 10) {
                            qVar.G(i14);
                        } else {
                            qVar.H(9);
                            int v4 = qVar.v() & 7;
                            if (qVar.f11345c - qVar.f11344b < v4) {
                                qVar.G(i14);
                            } else {
                                qVar.H(v4);
                                int i15 = qVar.f11345c;
                                int i16 = qVar.f11344b;
                                if (i15 - i16 < 4) {
                                    qVar.G(i14);
                                } else {
                                    if (u.d(qVar.f11343a, i16) == 443) {
                                        qVar.H(4);
                                        int A = qVar.A();
                                        if (qVar.f11345c - qVar.f11344b < A) {
                                            qVar.G(i14);
                                        } else {
                                            qVar.H(A);
                                        }
                                    }
                                    while (true) {
                                        int i17 = qVar.f11345c;
                                        int i18 = qVar.f11344b;
                                        if (i17 - i18 < 4 || (d5 = u.d(qVar.f11343a, i18)) == 442 || d5 == 441 || (d5 >>> 8) != 1) {
                                            break;
                                        }
                                        qVar.H(4);
                                        if (qVar.f11345c - qVar.f11344b < 2) {
                                            qVar.G(i14);
                                            break;
                                        }
                                        qVar.G(Math.min(qVar.f11345c, qVar.f11344b + qVar.A()));
                                    }
                                }
                            }
                        }
                        i10 = qVar.f11344b;
                    }
                } else {
                    if (j11 != -9223372036854775807L) {
                        return new e.C0071e(j11, -2, position + i10);
                    }
                    return e.C0071e.f6462d;
                }
            }
        }

        @Override // b3.e.f
        public final void b() {
            byte[] bArr = d2.y.f11366f;
            d2.q qVar = this.f11713b;
            qVar.getClass();
            qVar.E(bArr, bArr.length);
        }
    }

    public u(d2.v vVar, long j10, long j11) {
        super(new e.b(), new a(vVar), j10, j10 + 1, 0L, j11, 188L, CloseCodes.NORMAL_CLOSURE);
    }

    public static int d(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
