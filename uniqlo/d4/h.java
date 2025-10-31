package d4;

import androidx.media3.common.i;
import b3.f0;
import com.facebook.stetho.websocket.CloseCodes;
import d4.d0;
import java.util.Arrays;

/* compiled from: DtsReader.java */
/* loaded from: classes.dex */
public final class h implements j {

    /* renamed from: b, reason: collision with root package name */
    public final String f11526b;

    /* renamed from: c, reason: collision with root package name */
    public String f11527c;

    /* renamed from: d, reason: collision with root package name */
    public f0 f11528d;

    /* renamed from: f, reason: collision with root package name */
    public int f11530f;

    /* renamed from: g, reason: collision with root package name */
    public int f11531g;
    public long h;

    /* renamed from: i, reason: collision with root package name */
    public androidx.media3.common.i f11532i;

    /* renamed from: j, reason: collision with root package name */
    public int f11533j;

    /* renamed from: a, reason: collision with root package name */
    public final d2.q f11525a = new d2.q(new byte[18]);

    /* renamed from: e, reason: collision with root package name */
    public int f11529e = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f11534k = -9223372036854775807L;

    public h(String str) {
        this.f11526b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0239  */
    @Override // d4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d2.q qVar) {
        boolean z10;
        char c10;
        int i10;
        int i11;
        byte b9;
        boolean z11;
        int i12;
        int i13;
        byte b10;
        int i14;
        byte b11;
        int i15;
        byte b12;
        boolean z12;
        d2.p pVar;
        int i16;
        int i17;
        int i18;
        boolean z13;
        boolean z14;
        ac.g.j(this.f11528d);
        while (true) {
            int i19 = qVar.f11345c - qVar.f11344b;
            if (i19 > 0) {
                int i20 = this.f11529e;
                int i21 = 8;
                int i22 = 2;
                d2.q qVar2 = this.f11525a;
                if (i20 != 0) {
                    if (i20 != 1) {
                        if (i20 == 2) {
                            int min = Math.min(i19, this.f11533j - this.f11530f);
                            this.f11528d.a(min, qVar);
                            int i23 = this.f11530f + min;
                            this.f11530f = i23;
                            int i24 = this.f11533j;
                            if (i23 == i24) {
                                long j10 = this.f11534k;
                                if (j10 != -9223372036854775807L) {
                                    this.f11528d.b(j10, 1, i24, 0, null);
                                    this.f11534k += this.h;
                                }
                                this.f11529e = 0;
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        byte[] bArr = qVar2.f11343a;
                        int min2 = Math.min(i19, 18 - this.f11530f);
                        qVar.d(bArr, this.f11530f, min2);
                        int i25 = this.f11530f + min2;
                        this.f11530f = i25;
                        if (i25 == 18) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            byte[] bArr2 = qVar2.f11343a;
                            if (this.f11532i == null) {
                                String str = this.f11527c;
                                if (bArr2[0] == Byte.MAX_VALUE) {
                                    pVar = new d2.p(bArr2, bArr2.length);
                                } else {
                                    byte[] copyOf = Arrays.copyOf(bArr2, bArr2.length);
                                    byte b13 = copyOf[0];
                                    if (b13 != -2 && b13 != -1) {
                                        z12 = false;
                                    } else {
                                        z12 = true;
                                    }
                                    if (z12) {
                                        for (int i26 = 0; i26 < copyOf.length - 1; i26 += 2) {
                                            byte b14 = copyOf[i26];
                                            int i27 = i26 + 1;
                                            copyOf[i26] = copyOf[i27];
                                            copyOf[i27] = b14;
                                        }
                                    }
                                    d2.p pVar2 = new d2.p(copyOf, copyOf.length);
                                    if (copyOf[0] == 31) {
                                        d2.p pVar3 = new d2.p(copyOf, copyOf.length);
                                        while (pVar3.b() >= 16) {
                                            pVar3.m(i22);
                                            int g4 = pVar3.g(14) & 16383;
                                            int min3 = Math.min(8 - pVar2.f11338c, 14);
                                            int i28 = pVar2.f11338c;
                                            int i29 = (8 - i28) - min3;
                                            byte[] bArr3 = pVar2.f11336a;
                                            int i30 = pVar2.f11337b;
                                            byte b15 = (byte) (((65280 >> i28) | ((1 << i29) - 1)) & bArr3[i30]);
                                            bArr3[i30] = b15;
                                            int i31 = 14 - min3;
                                            bArr3[i30] = (byte) (b15 | ((g4 >>> i31) << i29));
                                            int i32 = i30 + 1;
                                            while (i31 > i21) {
                                                i31 -= 8;
                                                pVar2.f11336a[i32] = (byte) (g4 >>> i31);
                                                i32++;
                                                i21 = 8;
                                            }
                                            byte[] bArr4 = pVar2.f11336a;
                                            byte b16 = (byte) (bArr4[i32] & ((1 << r6) - 1));
                                            bArr4[i32] = b16;
                                            bArr4[i32] = (byte) (((g4 & ((1 << i31) - 1)) << (8 - i31)) | b16);
                                            pVar2.m(14);
                                            pVar2.a();
                                            i21 = 8;
                                            i22 = 2;
                                        }
                                    }
                                    pVar2.j(copyOf, copyOf.length);
                                    pVar = pVar2;
                                }
                                pVar.m(60);
                                int i33 = b3.l.f6520a[pVar.g(6)];
                                int i34 = b3.l.f6521b[pVar.g(4)];
                                int g10 = pVar.g(5);
                                if (g10 >= 29) {
                                    i17 = -1;
                                    i16 = 2;
                                } else {
                                    int i35 = b3.l.f6522c[g10] * CloseCodes.NORMAL_CLOSURE;
                                    i16 = 2;
                                    i17 = i35 / 2;
                                }
                                pVar.m(10);
                                if (pVar.g(i16) > 0) {
                                    i18 = 1;
                                } else {
                                    i18 = 0;
                                }
                                int i36 = i33 + i18;
                                i.a aVar = new i.a();
                                aVar.f3979a = str;
                                aVar.f3988k = "audio/vnd.dts";
                                aVar.f3984f = i17;
                                aVar.f4000x = i36;
                                aVar.f4001y = i34;
                                aVar.f3991n = null;
                                aVar.f3981c = this.f11526b;
                                androidx.media3.common.i iVar = new androidx.media3.common.i(aVar);
                                this.f11532i = iVar;
                                this.f11528d.c(iVar);
                                c10 = 0;
                            } else {
                                c10 = 0;
                            }
                            byte b17 = bArr2[c10];
                            if (b17 != -2) {
                                if (b17 != -1) {
                                    if (b17 != 31) {
                                        i10 = 4;
                                        i11 = ((3 & bArr2[5]) << 12) | ((bArr2[6] & 255) << 4);
                                        b9 = bArr2[7];
                                    } else {
                                        i15 = ((3 & bArr2[6]) << 12) | ((bArr2[7] & 255) << 4);
                                        b12 = bArr2[8];
                                    }
                                } else {
                                    i15 = ((3 & bArr2[7]) << 12) | ((bArr2[6] & 255) << 4);
                                    b12 = bArr2[9];
                                }
                                i12 = (i15 | ((b12 & 60) >> 2)) + 1;
                                z11 = true;
                                if (z11) {
                                    i12 = (i12 * 16) / 14;
                                }
                                this.f11533j = i12;
                                if (b17 == -2) {
                                    if (b17 != -1) {
                                        if (b17 != 31) {
                                            i13 = (bArr2[4] & 1) << 6;
                                            b10 = bArr2[5];
                                        } else {
                                            i13 = (7 & bArr2[5]) << 4;
                                            b11 = bArr2[6];
                                        }
                                    } else {
                                        int i37 = (bArr2[4] & 7) << 4;
                                        b11 = bArr2[7];
                                        i13 = i37;
                                    }
                                    i14 = b11 & 60;
                                    this.h = (int) ((((((i14 >> 2) | i13) + 1) * 32) * 1000000) / this.f11532i.H);
                                    qVar2.G(0);
                                    this.f11528d.a(18, qVar2);
                                    this.f11529e = 2;
                                } else {
                                    i13 = (bArr2[5] & 1) << 6;
                                    b10 = bArr2[4];
                                }
                                i14 = b10 & 252;
                                this.h = (int) ((((((i14 >> 2) | i13) + 1) * 32) * 1000000) / this.f11532i.H);
                                qVar2.G(0);
                                this.f11528d.a(18, qVar2);
                                this.f11529e = 2;
                            } else {
                                i10 = 4;
                                i11 = ((bArr2[4] & 3) << 12) | ((bArr2[7] & 255) << 4);
                                b9 = bArr2[6];
                            }
                            i12 = (i11 | ((b9 & 240) >> i10)) + 1;
                            z11 = false;
                            if (z11) {
                            }
                            this.f11533j = i12;
                            if (b17 == -2) {
                            }
                            i14 = b10 & 252;
                            this.h = (int) ((((((i14 >> 2) | i13) + 1) * 32) * 1000000) / this.f11532i.H);
                            qVar2.G(0);
                            this.f11528d.a(18, qVar2);
                            this.f11529e = 2;
                        }
                    }
                } else {
                    while (true) {
                        if (qVar.f11345c - qVar.f11344b > 0) {
                            int i38 = this.f11531g << 8;
                            this.f11531g = i38;
                            int v4 = i38 | qVar.v();
                            this.f11531g = v4;
                            if (v4 != 2147385345 && v4 != -25230976 && v4 != 536864768 && v4 != -14745368) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (z14) {
                                byte[] bArr5 = qVar2.f11343a;
                                bArr5[0] = (byte) ((v4 >> 24) & 255);
                                bArr5[1] = (byte) ((v4 >> 16) & 255);
                                bArr5[2] = (byte) ((v4 >> 8) & 255);
                                bArr5[3] = (byte) (v4 & 255);
                                this.f11530f = 4;
                                this.f11531g = 0;
                                z13 = true;
                                break;
                            }
                        } else {
                            z13 = false;
                            break;
                        }
                    }
                    if (z13) {
                        this.f11529e = 1;
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // d4.j
    public final void c() {
        this.f11529e = 0;
        this.f11530f = 0;
        this.f11531g = 0;
        this.f11534k = -9223372036854775807L;
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11527c = dVar.f11489e;
        dVar.b();
        this.f11528d = pVar.t(dVar.f11488d, 1);
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11534k = j10;
        }
    }

    @Override // d4.j
    public final void d() {
    }
}
