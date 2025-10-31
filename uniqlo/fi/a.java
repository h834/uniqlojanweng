package fi;

import aj.t;
import com.facebook.stetho.dumpapp.Framer;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.text.DecimalFormat;
import java.util.Map;
import n2.p;
import sh.b;
import sh.j;
import sh.k;
import sh.l;
import sh.m;
import yb.q3;

/* compiled from: MaxiCodeReader.java */
/* loaded from: classes2.dex */
public final class a implements j {

    /* renamed from: b, reason: collision with root package name */
    public static final m[] f13986b = new m[0];

    /* renamed from: a, reason: collision with root package name */
    public final p f13987a = new p(4);

    @Override // sh.j
    public final k a(q3 q3Var) {
        return b(q3Var, null);
    }

    @Override // sh.j
    public final k b(q3 q3Var, Map<b, ?> map) {
        int[] iArr;
        int i10;
        byte[] bArr;
        String valueOf;
        boolean z10;
        zh.b e10 = q3Var.e();
        int i11 = e10.f38384a;
        int i12 = -1;
        int i13 = e10.f38385b;
        int i14 = -1;
        int i15 = i13;
        for (int i16 = 0; i16 < i13; i16++) {
            int i17 = 0;
            while (true) {
                int i18 = e10.f38386c;
                if (i17 < i18) {
                    int i19 = e10.f38387d[(i18 * i16) + i17];
                    if (i19 != 0) {
                        if (i16 < i15) {
                            i15 = i16;
                        }
                        if (i16 > i14) {
                            i14 = i16;
                        }
                        int i20 = i17 << 5;
                        if (i20 < i11) {
                            int i21 = 0;
                            while ((i19 << (31 - i21)) == 0) {
                                i21++;
                            }
                            int i22 = i21 + i20;
                            if (i22 < i11) {
                                i11 = i22;
                            }
                        }
                        if (i20 + 31 > i12) {
                            int i23 = 31;
                            while ((i19 >>> i23) == 0) {
                                i23--;
                            }
                            int i24 = i20 + i23;
                            if (i24 > i12) {
                                i12 = i24;
                            }
                        }
                    }
                    i17++;
                }
            }
        }
        if (i12 >= i11 && i14 >= i15) {
            iArr = new int[]{i11, i15, (i12 - i11) + 1, (i14 - i15) + 1};
        } else {
            iArr = null;
        }
        if (iArr != null) {
            int i25 = iArr[0];
            int i26 = iArr[1];
            int i27 = iArr[2];
            int i28 = iArr[3];
            int i29 = (30 + 31) / 32;
            int[] iArr2 = new int[i29 * 33];
            int i30 = 0;
            while (true) {
                if (i30 >= 33) {
                    break;
                }
                int i31 = (((i28 / 2) + (i30 * i28)) / 33) + i26;
                for (int i32 = 0; i32 < 30; i32++) {
                    if (e10.c((((((i30 & 1) * i27) / 2) + ((i27 / 2) + (i32 * i27))) / 30) + i25, i31)) {
                        int i33 = (i32 / 32) + (i30 * i29);
                        iArr2[i33] = (1 << (i32 & 31)) | iArr2[i33];
                    }
                }
                i30++;
            }
            p pVar = this.f13987a;
            pVar.getClass();
            byte[] bArr2 = new byte[144];
            int i34 = 0;
            for (i10 = 33; i34 < i10; i10 = 33) {
                int[] iArr3 = t.f1124r[i34];
                for (int i35 = 0; i35 < 30; i35++) {
                    int i36 = iArr3[i35];
                    if (i36 >= 0) {
                        if (((iArr2[(i35 / 32) + (i34 * i29)] >>> (i35 & 31)) & 1) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            int i37 = i36 / 6;
                            bArr2[i37] = (byte) (((byte) (1 << (5 - (i36 % 6)))) | bArr2[i37]);
                        }
                    }
                }
                i34++;
            }
            pVar.b(bArr2, 0, 10, 10, 0);
            int i38 = bArr2[0] & 15;
            if (i38 != 2 && i38 != 3 && i38 != 4) {
                if (i38 == 5) {
                    pVar.b(bArr2, 20, 68, 56, 1);
                    pVar.b(bArr2, 20, 68, 56, 2);
                    bArr = new byte[78];
                } else {
                    throw FormatException.a();
                }
            } else {
                pVar.b(bArr2, 20, 84, 40, 1);
                pVar.b(bArr2, 20, 84, 40, 2);
                bArr = new byte[94];
            }
            System.arraycopy(bArr2, 0, bArr, 0, 10);
            System.arraycopy(bArr2, 20, bArr, 10, bArr.length - 10);
            StringBuilder sb2 = new StringBuilder(144);
            if (i38 != 2 && i38 != 3) {
                if (i38 != 4) {
                    if (i38 == 5) {
                        sb2.append(rg.b.g(bArr, 1, 77));
                    }
                } else {
                    sb2.append(rg.b.g(bArr, 1, 93));
                }
            } else {
                if (i38 == 2) {
                    valueOf = new DecimalFormat("0000000000".substring(0, rg.b.d(bArr, new byte[]{39, 40, 41, 42, 31, 32}))).format(rg.b.d(bArr, new byte[]{Framer.ENTER_FRAME_PREFIX, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2}));
                } else {
                    String[] strArr = rg.b.f29681c;
                    valueOf = String.valueOf(new char[]{strArr[0].charAt(rg.b.d(bArr, new byte[]{39, 40, 41, 42, 31, 32})), strArr[0].charAt(rg.b.d(bArr, new byte[]{Framer.ENTER_FRAME_PREFIX, 34, 35, 36, 25, 26})), strArr[0].charAt(rg.b.d(bArr, new byte[]{27, 28, 29, 30, 19, 20})), strArr[0].charAt(rg.b.d(bArr, new byte[]{21, 22, 23, 24, 13, 14})), strArr[0].charAt(rg.b.d(bArr, new byte[]{15, 16, 17, 18, 7, 8})), strArr[0].charAt(rg.b.d(bArr, new byte[]{9, 10, 11, 12, 1, 2}))});
                }
                DecimalFormat decimalFormat = new DecimalFormat("000");
                String format = decimalFormat.format(rg.b.d(bArr, new byte[]{53, 54, 43, 44, Framer.STDIN_FRAME_PREFIX, 46, 47, 48, 37, 38}));
                String format2 = decimalFormat.format(rg.b.d(bArr, new byte[]{55, 56, 57, 58, 59, 60, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52}));
                sb2.append(rg.b.g(bArr, 10, 84));
                if (sb2.toString().startsWith("[)>\u001e01\u001d")) {
                    sb2.insert(9, valueOf + (char) 29 + format + (char) 29 + format2 + (char) 29);
                } else {
                    sb2.insert(0, valueOf + (char) 29 + format + (char) 29 + format2 + (char) 29);
                }
            }
            String sb3 = sb2.toString();
            String valueOf2 = String.valueOf(i38);
            k kVar = new k(sb3, bArr, f13986b, sh.a.MAXICODE);
            if (valueOf2 != null) {
                kVar.b(l.ERROR_CORRECTION_LEVEL, valueOf2);
            }
            return kVar;
        }
        throw NotFoundException.f10502c;
    }

    @Override // sh.j
    public final void reset() {
    }
}
