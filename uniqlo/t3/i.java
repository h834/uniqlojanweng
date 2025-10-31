package t3;

import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import androidx.media3.common.m;
import b3.h0;
import b3.i0;
import d2.k;
import d2.q;
import java.util.ArrayList;
import java.util.Arrays;
import t3.h;
import xd.t;

/* compiled from: VorbisReader.java */
/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: n, reason: collision with root package name */
    public a f31518n;

    /* renamed from: o, reason: collision with root package name */
    public int f31519o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f31520p;

    /* renamed from: q, reason: collision with root package name */
    public i0.c f31521q;

    /* renamed from: r, reason: collision with root package name */
    public i0.a f31522r;

    /* compiled from: VorbisReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final i0.c f31523a;

        /* renamed from: b, reason: collision with root package name */
        public final i0.a f31524b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f31525c;

        /* renamed from: d, reason: collision with root package name */
        public final i0.b[] f31526d;

        /* renamed from: e, reason: collision with root package name */
        public final int f31527e;

        public a(i0.c cVar, i0.a aVar, byte[] bArr, i0.b[] bVarArr, int i10) {
            this.f31523a = cVar;
            this.f31524b = aVar;
            this.f31525c = bArr;
            this.f31526d = bVarArr;
            this.f31527e = i10;
        }
    }

    @Override // t3.h
    public final void a(long j10) {
        boolean z10;
        this.f31510g = j10;
        int i10 = 0;
        if (j10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f31520p = z10;
        i0.c cVar = this.f31521q;
        if (cVar != null) {
            i10 = cVar.f6510e;
        }
        this.f31519o = i10;
    }

    @Override // t3.h
    public final long b(q qVar) {
        int i10;
        int i11 = 0;
        byte b9 = qVar.f11343a[0];
        if ((b9 & 1) == 1) {
            return -1L;
        }
        a aVar = this.f31518n;
        ac.g.j(aVar);
        boolean z10 = aVar.f31526d[(b9 >> 1) & (255 >>> (8 - aVar.f31527e))].f6505a;
        i0.c cVar = aVar.f31523a;
        if (!z10) {
            i10 = cVar.f6510e;
        } else {
            i10 = cVar.f6511f;
        }
        if (this.f31520p) {
            i11 = (this.f31519o + i10) / 4;
        }
        long j10 = i11;
        byte[] bArr = qVar.f11343a;
        int length = bArr.length;
        int i12 = qVar.f11345c + 4;
        if (length < i12) {
            byte[] copyOf = Arrays.copyOf(bArr, i12);
            qVar.E(copyOf, copyOf.length);
        } else {
            qVar.F(i12);
        }
        byte[] bArr2 = qVar.f11343a;
        int i13 = qVar.f11345c;
        bArr2[i13 - 4] = (byte) (j10 & 255);
        bArr2[i13 - 3] = (byte) ((j10 >>> 8) & 255);
        bArr2[i13 - 2] = (byte) ((j10 >>> 16) & 255);
        bArr2[i13 - 1] = (byte) ((j10 >>> 24) & 255);
        this.f31520p = true;
        this.f31519o = i10;
        return j10;
    }

    @Override // t3.h
    public final boolean c(q qVar, long j10, h.a aVar) {
        a aVar2;
        int i10;
        int i11;
        i0.c cVar;
        int i12;
        i0.c cVar2;
        byte[] bArr;
        i0.c cVar3;
        int i13;
        int i14;
        if (this.f31518n != null) {
            aVar.f31516a.getClass();
            return false;
        }
        i0.c cVar4 = this.f31521q;
        int i15 = 4;
        if (cVar4 == null) {
            i0.c(1, qVar, false);
            qVar.m();
            int v4 = qVar.v();
            int m4 = qVar.m();
            int i16 = qVar.i();
            if (i16 <= 0) {
                i13 = -1;
            } else {
                i13 = i16;
            }
            int i17 = qVar.i();
            if (i17 <= 0) {
                i14 = -1;
            } else {
                i14 = i17;
            }
            qVar.i();
            int v10 = qVar.v();
            int pow = (int) Math.pow(2.0d, v10 & 15);
            int pow2 = (int) Math.pow(2.0d, (v10 & 240) >> 4);
            qVar.v();
            this.f31521q = new i0.c(v4, m4, i13, i14, pow, pow2, Arrays.copyOf(qVar.f11343a, qVar.f11345c));
        } else {
            i0.a aVar3 = this.f31522r;
            if (aVar3 == null) {
                this.f31522r = i0.b(qVar, true, true);
            } else {
                int i18 = qVar.f11345c;
                byte[] bArr2 = new byte[i18];
                System.arraycopy(qVar.f11343a, 0, bArr2, 0, i18);
                int i19 = 5;
                i0.c(5, qVar, false);
                int v11 = qVar.v() + 1;
                h0 h0Var = new h0(qVar.f11343a);
                h0Var.c(qVar.f11344b * 8);
                int i20 = 0;
                while (i20 < v11) {
                    if (h0Var.b(24) == 5653314) {
                        int b9 = h0Var.b(16);
                        int b10 = h0Var.b(24);
                        long[] jArr = new long[b10];
                        long j11 = 0;
                        if (!h0Var.a()) {
                            boolean a10 = h0Var.a();
                            int i21 = 0;
                            while (i21 < b10) {
                                if (a10) {
                                    if (h0Var.a()) {
                                        cVar3 = cVar4;
                                        jArr[i21] = h0Var.b(i19) + 1;
                                    } else {
                                        cVar3 = cVar4;
                                        jArr[i21] = 0;
                                    }
                                } else {
                                    cVar3 = cVar4;
                                    jArr[i21] = h0Var.b(i19) + 1;
                                }
                                i21++;
                                cVar4 = cVar3;
                                i15 = 4;
                            }
                            cVar2 = cVar4;
                            bArr = bArr2;
                        } else {
                            cVar2 = cVar4;
                            int b11 = h0Var.b(i19) + 1;
                            int i22 = 0;
                            while (i22 < b10) {
                                int i23 = 0;
                                for (int i24 = b10 - i22; i24 > 0; i24 >>>= 1) {
                                    i23++;
                                }
                                int b12 = h0Var.b(i23);
                                int i25 = 0;
                                while (i25 < b12 && i22 < b10) {
                                    jArr[i22] = b11;
                                    i22++;
                                    i25++;
                                    bArr2 = bArr2;
                                }
                                b11++;
                                bArr2 = bArr2;
                            }
                            bArr = bArr2;
                            i15 = 4;
                        }
                        int b13 = h0Var.b(i15);
                        if (b13 <= 2) {
                            if (b13 == 1 || b13 == 2) {
                                h0Var.c(32);
                                h0Var.c(32);
                                int b14 = h0Var.b(i15) + 1;
                                h0Var.c(1);
                                if (b13 == 1) {
                                    if (b9 != 0) {
                                        j11 = (long) Math.floor(Math.pow(b10, 1.0d / b9));
                                    }
                                } else {
                                    j11 = b10 * b9;
                                }
                                h0Var.c((int) (b14 * j11));
                            }
                            i20++;
                            bArr2 = bArr;
                            cVar4 = cVar2;
                            i15 = 4;
                            i19 = 5;
                        } else {
                            throw ParserException.a("lookup type greater than 2 not decodable: " + b13, null);
                        }
                    } else {
                        throw ParserException.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((h0Var.f6495c * 8) + h0Var.f6496d), null);
                    }
                }
                i0.c cVar5 = cVar4;
                byte[] bArr3 = bArr2;
                int i26 = 6;
                int b15 = h0Var.b(6) + 1;
                for (int i27 = 0; i27 < b15; i27++) {
                    if (h0Var.b(16) != 0) {
                        throw ParserException.a("placeholder of time domain transforms not zeroed out", null);
                    }
                }
                int i28 = 1;
                int b16 = h0Var.b(6) + 1;
                int i29 = 0;
                while (true) {
                    int i30 = 3;
                    if (i29 < b16) {
                        int b17 = h0Var.b(16);
                        if (b17 != 0) {
                            if (b17 == i28) {
                                int b18 = h0Var.b(5);
                                int[] iArr = new int[b18];
                                int i31 = -1;
                                for (int i32 = 0; i32 < b18; i32++) {
                                    int b19 = h0Var.b(4);
                                    iArr[i32] = b19;
                                    if (b19 > i31) {
                                        i31 = b19;
                                    }
                                }
                                int i33 = i31 + 1;
                                int[] iArr2 = new int[i33];
                                int i34 = 0;
                                while (i34 < i33) {
                                    iArr2[i34] = h0Var.b(i30) + 1;
                                    int b20 = h0Var.b(2);
                                    int i35 = 8;
                                    if (b20 > 0) {
                                        h0Var.c(8);
                                    }
                                    int i36 = 0;
                                    for (int i37 = 1; i36 < (i37 << b20); i37 = 1) {
                                        h0Var.c(i35);
                                        i36++;
                                        i35 = 8;
                                    }
                                    i34++;
                                    i30 = 3;
                                }
                                h0Var.c(2);
                                int b21 = h0Var.b(4);
                                int i38 = 0;
                                int i39 = 0;
                                for (int i40 = 0; i40 < b18; i40++) {
                                    i38 += iArr2[iArr[i40]];
                                    while (i39 < i38) {
                                        h0Var.c(b21);
                                        i39++;
                                    }
                                }
                            } else {
                                throw ParserException.a("floor type greater than 1 not decodable: " + b17, null);
                            }
                        } else {
                            int i41 = 8;
                            h0Var.c(8);
                            h0Var.c(16);
                            h0Var.c(16);
                            h0Var.c(6);
                            h0Var.c(8);
                            int b22 = h0Var.b(4) + 1;
                            int i42 = 0;
                            while (i42 < b22) {
                                h0Var.c(i41);
                                i42++;
                                i41 = 8;
                            }
                        }
                        i29++;
                        i26 = 6;
                        i28 = 1;
                    } else {
                        int i43 = 1;
                        int b23 = h0Var.b(i26) + 1;
                        int i44 = 0;
                        while (i44 < b23) {
                            if (h0Var.b(16) <= 2) {
                                h0Var.c(24);
                                h0Var.c(24);
                                h0Var.c(24);
                                int b24 = h0Var.b(i26) + i43;
                                int i45 = 8;
                                h0Var.c(8);
                                int[] iArr3 = new int[b24];
                                for (int i46 = 0; i46 < b24; i46++) {
                                    int b25 = h0Var.b(3);
                                    if (h0Var.a()) {
                                        i12 = h0Var.b(5);
                                    } else {
                                        i12 = 0;
                                    }
                                    iArr3[i46] = (i12 * 8) + b25;
                                }
                                int i47 = 0;
                                while (i47 < b24) {
                                    int i48 = 0;
                                    while (i48 < i45) {
                                        if ((iArr3[i47] & (1 << i48)) != 0) {
                                            h0Var.c(i45);
                                        }
                                        i48++;
                                        i45 = 8;
                                    }
                                    i47++;
                                    i45 = 8;
                                }
                                i44++;
                                i26 = 6;
                                i43 = 1;
                            } else {
                                throw ParserException.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int b26 = h0Var.b(i26) + 1;
                        int i49 = 0;
                        while (i49 < b26) {
                            int b27 = h0Var.b(16);
                            if (b27 != 0) {
                                k.c("VorbisUtil", "mapping type other than 0 not supported: " + b27);
                                cVar = cVar5;
                            } else {
                                if (h0Var.a()) {
                                    i10 = 1;
                                    i11 = h0Var.b(4) + 1;
                                } else {
                                    i10 = 1;
                                    i11 = 1;
                                }
                                boolean a11 = h0Var.a();
                                cVar = cVar5;
                                int i50 = cVar.f6506a;
                                if (a11) {
                                    int b28 = h0Var.b(8) + i10;
                                    for (int i51 = 0; i51 < b28; i51++) {
                                        int i52 = i50 - 1;
                                        int i53 = 0;
                                        for (int i54 = i52; i54 > 0; i54 >>>= 1) {
                                            i53++;
                                        }
                                        h0Var.c(i53);
                                        int i55 = 0;
                                        while (i52 > 0) {
                                            i55++;
                                            i52 >>>= 1;
                                        }
                                        h0Var.c(i55);
                                    }
                                }
                                if (h0Var.b(2) == 0) {
                                    if (i11 > 1) {
                                        for (int i56 = 0; i56 < i50; i56++) {
                                            h0Var.c(4);
                                        }
                                    }
                                    for (int i57 = 0; i57 < i11; i57++) {
                                        h0Var.c(8);
                                        h0Var.c(8);
                                        h0Var.c(8);
                                    }
                                } else {
                                    throw ParserException.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                            i49++;
                            cVar5 = cVar;
                        }
                        i0.c cVar6 = cVar5;
                        int b29 = h0Var.b(6) + 1;
                        i0.b[] bVarArr = new i0.b[b29];
                        for (int i58 = 0; i58 < b29; i58++) {
                            boolean a12 = h0Var.a();
                            h0Var.b(16);
                            h0Var.b(16);
                            h0Var.b(8);
                            bVarArr[i58] = new i0.b(a12);
                        }
                        if (h0Var.a()) {
                            int i59 = 0;
                            for (int i60 = b29 - 1; i60 > 0; i60 >>>= 1) {
                                i59++;
                            }
                            aVar2 = new a(cVar6, aVar3, bArr3, bVarArr, i59);
                        } else {
                            throw ParserException.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        aVar2 = null;
        this.f31518n = aVar2;
        if (aVar2 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        i0.c cVar7 = aVar2.f31523a;
        arrayList.add(cVar7.f6512g);
        arrayList.add(aVar2.f31525c);
        m a13 = i0.a(t.r(aVar2.f31524b.f6504a));
        i.a aVar4 = new i.a();
        aVar4.f3988k = "audio/vorbis";
        aVar4.f3984f = cVar7.f6509d;
        aVar4.f3985g = cVar7.f6508c;
        aVar4.f4000x = cVar7.f6506a;
        aVar4.f4001y = cVar7.f6507b;
        aVar4.f3990m = arrayList;
        aVar4.f3986i = a13;
        aVar.f31516a = new androidx.media3.common.i(aVar4);
        return true;
    }

    @Override // t3.h
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f31518n = null;
            this.f31521q = null;
            this.f31522r = null;
        }
        this.f31519o = 0;
        this.f31520p = false;
    }
}
