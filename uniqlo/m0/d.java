package m0;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: PathParser.java */
/* loaded from: classes.dex */
public final class d {
    public static boolean a(a[] aVarArr, a[] aVarArr2) {
        if (aVarArr == null || aVarArr2 == null || aVarArr.length != aVarArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar = aVarArr[i10];
            char c10 = aVar.f23019a;
            a aVar2 = aVarArr2[i10];
            if (c10 != aVar2.f23019a || aVar.f23020b.length != aVar2.f23020b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i10) {
        if (i10 >= 0) {
            int length = fArr.length;
            if (length >= 0) {
                int i11 = i10 - 0;
                int min = Math.min(i11, length - 0);
                float[] fArr2 = new float[i11];
                System.arraycopy(fArr, 0, fArr2, 0, min);
                return fArr2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x008a, code lost:
    
        if (r13 == 0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097 A[Catch: NumberFormatException -> 0x00bc, LOOP:3: B:29:0x006c->B:40:0x0097, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00bc, blocks: (B:26:0x0059, B:29:0x006c, B:31:0x0072, B:36:0x0080, B:40:0x0097, B:44:0x009c, B:49:0x00ac, B:61:0x00b1), top: B:25:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c A[Catch: NumberFormatException -> 0x00bc, TryCatch #0 {NumberFormatException -> 0x00bc, blocks: (B:26:0x0059, B:29:0x006c, B:31:0x0072, B:36:0x0080, B:40:0x0097, B:44:0x009c, B:49:0x00ac, B:61:0x00b1), top: B:25:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac A[Catch: NumberFormatException -> 0x00bc, TryCatch #0 {NumberFormatException -> 0x00bc, blocks: (B:26:0x0059, B:29:0x006c, B:31:0x0072, B:36:0x0080, B:40:0x0097, B:44:0x009c, B:49:0x00ac, B:61:0x00b1), top: B:25:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a[] c(String str) {
        String trim;
        float[] fArr;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i11 < str.length()) {
            while (i11 < str.length()) {
                char charAt = str.charAt(i11);
                if ((charAt - 'Z') * (charAt - 'A') > 0) {
                    if ((charAt - 'z') * (charAt - 'a') > 0) {
                        continue;
                        i11++;
                    }
                }
                if (charAt != 'e' && charAt != 'E') {
                    trim = str.substring(i10, i11).trim();
                    if (trim.length() > 0) {
                        if (trim.charAt(i12) != 'z' && trim.charAt(i12) != 'Z') {
                            try {
                                float[] fArr2 = new float[trim.length()];
                                int length = trim.length();
                                int i13 = 1;
                                int i14 = i12;
                                while (i13 < length) {
                                    int i15 = i14;
                                    int i16 = i15;
                                    int i17 = i16;
                                    int i18 = i13;
                                    while (i18 < trim.length()) {
                                        char charAt2 = trim.charAt(i18);
                                        if (charAt2 != ' ') {
                                            if (charAt2 != 'E' && charAt2 != 'e') {
                                                switch (charAt2) {
                                                    case '-':
                                                        if (i18 != i13) {
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i16 == 0) {
                                                            i16 = 1;
                                                            break;
                                                        }
                                                        break;
                                                }
                                                i15 = 1;
                                            } else {
                                                i17 = 1;
                                                if (i14 != 0) {
                                                    i18++;
                                                } else {
                                                    if (i13 < i18) {
                                                        fArr2[i12] = Float.parseFloat(trim.substring(i13, i18));
                                                        i12++;
                                                    }
                                                    if (i15 != 0) {
                                                        i18++;
                                                    }
                                                    i13 = i18;
                                                    i14 = 0;
                                                }
                                            }
                                        }
                                        i14 = 1;
                                        i17 = 0;
                                        if (i14 != 0) {
                                        }
                                    }
                                    if (i13 < i18) {
                                    }
                                    if (i15 != 0) {
                                    }
                                    i13 = i18;
                                    i14 = 0;
                                }
                                fArr = b(fArr2, i12);
                                i12 = 0;
                            } catch (NumberFormatException e10) {
                                throw new RuntimeException(a0.f.i("error in parsing \"", trim, "\""), e10);
                            }
                        } else {
                            fArr = new float[i12];
                        }
                        arrayList.add(new a(trim.charAt(i12), fArr));
                    }
                    i12 = 0;
                    int i19 = i11;
                    i11++;
                    i10 = i19;
                }
                i11++;
            }
            trim = str.substring(i10, i11).trim();
            if (trim.length() > 0) {
            }
            i12 = 0;
            int i192 = i11;
            i11++;
            i10 = i192;
        }
        if (i11 - i10 == 1 && i10 < str.length()) {
            arrayList.add(new a(str.charAt(i10), new float[0]));
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    public static Path d(String str) {
        Path path = new Path();
        a[] c10 = c(str);
        if (c10 != null) {
            try {
                a.b(c10, path);
                return path;
            } catch (RuntimeException e10) {
                throw new RuntimeException(a0.a.k("Error in parsing ", str), e10);
            }
        }
        return null;
    }

    public static a[] e(a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        a[] aVarArr2 = new a[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            aVarArr2[i10] = new a(aVarArr[i10]);
        }
        return aVarArr2;
    }

    /* compiled from: PathParser.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public char f23019a;

        /* renamed from: b, reason: collision with root package name */
        public final float[] f23020b;

        public a(char c10, float[] fArr) {
            this.f23019a = c10;
            this.f23020b = fArr;
        }

        public static void a(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z10, boolean z11) {
            double d5;
            double d10;
            boolean z12;
            double radians = Math.toRadians(f16);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d11 = f10;
            double d12 = f11;
            double d13 = (d12 * sin) + (d11 * cos);
            double d14 = d11;
            double d15 = f14;
            double d16 = d13 / d15;
            double d17 = f15;
            double d18 = ((d12 * cos) + ((-f10) * sin)) / d17;
            double d19 = d12;
            double d20 = f13;
            double d21 = ((d20 * sin) + (f12 * cos)) / d15;
            double d22 = ((d20 * cos) + ((-f12) * sin)) / d17;
            double d23 = d16 - d21;
            double d24 = d18 - d22;
            double d25 = (d16 + d21) / 2.0d;
            double d26 = (d18 + d22) / 2.0d;
            double d27 = (d24 * d24) + (d23 * d23);
            if (d27 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d28 = (1.0d / d27) - 0.25d;
            if (d28 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d27);
                float sqrt = (float) (Math.sqrt(d27) / 1.99999d);
                a(path, f10, f11, f12, f13, f14 * sqrt, f15 * sqrt, f16, z10, z11);
                return;
            }
            double sqrt2 = Math.sqrt(d28);
            double d29 = d23 * sqrt2;
            double d30 = sqrt2 * d24;
            if (z10 == z11) {
                d5 = d25 - d30;
                d10 = d26 + d29;
            } else {
                d5 = d25 + d30;
                d10 = d26 - d29;
            }
            double atan2 = Math.atan2(d18 - d10, d16 - d5);
            double atan22 = Math.atan2(d22 - d10, d21 - d5) - atan2;
            if (atan22 >= 0.0d) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z11 != z12) {
                if (atan22 > 0.0d) {
                    atan22 -= 6.283185307179586d;
                } else {
                    atan22 += 6.283185307179586d;
                }
            }
            double d31 = d5 * d15;
            double d32 = d10 * d17;
            double d33 = (d31 * cos) - (d32 * sin);
            double d34 = (d32 * cos) + (d31 * sin);
            int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
            double cos2 = Math.cos(radians);
            double sin2 = Math.sin(radians);
            double cos3 = Math.cos(atan2);
            double sin3 = Math.sin(atan2);
            double d35 = -d15;
            double d36 = d35 * cos2;
            double d37 = d17 * sin2;
            double d38 = (d36 * sin3) - (d37 * cos3);
            double d39 = d35 * sin2;
            double d40 = d17 * cos2;
            double d41 = (cos3 * d40) + (sin3 * d39);
            double d42 = d40;
            double d43 = atan22 / ceil;
            int i10 = 0;
            while (i10 < ceil) {
                double d44 = atan2 + d43;
                double sin4 = Math.sin(d44);
                double cos4 = Math.cos(d44);
                double d45 = d43;
                double d46 = (((d15 * cos2) * cos4) + d33) - (d37 * sin4);
                double d47 = d42;
                double d48 = d33;
                double d49 = (d47 * sin4) + (d15 * sin2 * cos4) + d34;
                double d50 = (d36 * sin4) - (d37 * cos4);
                double d51 = (cos4 * d47) + (sin4 * d39);
                double d52 = d44 - atan2;
                double tan = Math.tan(d52 / 2.0d);
                double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d52)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d38 * sqrt3) + d14), (float) ((d41 * sqrt3) + d19), (float) (d46 - (sqrt3 * d50)), (float) (d49 - (sqrt3 * d51)), (float) d46, (float) d49);
                i10++;
                atan2 = d44;
                d39 = d39;
                cos2 = cos2;
                ceil = ceil;
                d41 = d51;
                d15 = d15;
                d38 = d50;
                d14 = d46;
                d19 = d49;
                d33 = d48;
                d43 = d45;
                d42 = d47;
            }
        }

        public static void b(a[] aVarArr, Path path) {
            int i10;
            int i11;
            char c10;
            a aVar;
            int i12;
            boolean z10;
            boolean z11;
            float f10;
            float f11;
            boolean z12;
            boolean z13;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            float f24;
            float f25;
            float f26;
            float f27;
            float f28;
            float f29;
            float f30;
            a[] aVarArr2 = aVarArr;
            int i13 = 6;
            float[] fArr = new float[6];
            char c11 = 'm';
            int i14 = 0;
            char c12 = 'm';
            int i15 = 0;
            while (i15 < aVarArr2.length) {
                a aVar2 = aVarArr2[i15];
                char c13 = aVar2.f23019a;
                float f31 = fArr[i14];
                float f32 = fArr[1];
                float f33 = fArr[2];
                float f34 = fArr[3];
                float f35 = fArr[4];
                float f36 = fArr[5];
                switch (c13) {
                    case 'A':
                    case 'a':
                        i10 = 7;
                        break;
                    case 'C':
                    case 'c':
                        i10 = i13;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case 'v':
                        i10 = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case 'q':
                    case 's':
                        i10 = 4;
                        break;
                    case 'Z':
                    case 'z':
                        path.close();
                        path.moveTo(f35, f36);
                        f31 = f35;
                        f33 = f31;
                        f32 = f36;
                        f34 = f32;
                        break;
                }
                i10 = 2;
                float f37 = f35;
                float f38 = f36;
                float f39 = f31;
                float f40 = f32;
                int i16 = i14;
                while (true) {
                    float[] fArr2 = aVar2.f23020b;
                    if (i16 < fArr2.length) {
                        if (c13 != 'A') {
                            if (c13 != 'C') {
                                if (c13 != 'H') {
                                    if (c13 != 'Q') {
                                        if (c13 != 'V') {
                                            if (c13 != 'a') {
                                                if (c13 != 'c') {
                                                    if (c13 != 'h') {
                                                        if (c13 != 'q') {
                                                            if (c13 != 'v') {
                                                                if (c13 != 'L') {
                                                                    if (c13 != 'M') {
                                                                        if (c13 != 'S') {
                                                                            if (c13 != 'T') {
                                                                                if (c13 != 'l') {
                                                                                    if (c13 != c11) {
                                                                                        if (c13 != 's') {
                                                                                            if (c13 == 't') {
                                                                                                if (c12 != 'q' && c12 != 't' && c12 != 'Q' && c12 != 'T') {
                                                                                                    f30 = 0.0f;
                                                                                                    f29 = 0.0f;
                                                                                                } else {
                                                                                                    f29 = f39 - f33;
                                                                                                    f30 = f40 - f34;
                                                                                                }
                                                                                                int i17 = i16 + 0;
                                                                                                int i18 = i16 + 1;
                                                                                                path.rQuadTo(f29, f30, fArr2[i17], fArr2[i18]);
                                                                                                float f41 = f29 + f39;
                                                                                                float f42 = f30 + f40;
                                                                                                f39 += fArr2[i17];
                                                                                                f40 += fArr2[i18];
                                                                                                f34 = f42;
                                                                                                f33 = f41;
                                                                                            }
                                                                                            i11 = i16;
                                                                                        } else {
                                                                                            if (c12 != 'c' && c12 != 's' && c12 != 'C' && c12 != 'S') {
                                                                                                f27 = 0.0f;
                                                                                                f28 = 0.0f;
                                                                                            } else {
                                                                                                float f43 = f39 - f33;
                                                                                                f27 = f40 - f34;
                                                                                                f28 = f43;
                                                                                            }
                                                                                            int i19 = i16 + 0;
                                                                                            int i20 = i16 + 1;
                                                                                            int i21 = i16 + 2;
                                                                                            int i22 = i16 + 3;
                                                                                            i11 = i16;
                                                                                            f12 = f40;
                                                                                            float f44 = f39;
                                                                                            path.rCubicTo(f28, f27, fArr2[i19], fArr2[i20], fArr2[i21], fArr2[i22]);
                                                                                            f13 = fArr2[i19] + f44;
                                                                                            f14 = fArr2[i20] + f12;
                                                                                            f15 = f44 + fArr2[i21];
                                                                                            f16 = fArr2[i22];
                                                                                        }
                                                                                    } else {
                                                                                        i11 = i16;
                                                                                        float f45 = fArr2[i11 + 0];
                                                                                        f39 += f45;
                                                                                        float f46 = fArr2[i11 + 1];
                                                                                        f40 += f46;
                                                                                        if (i11 > 0) {
                                                                                            path.rLineTo(f45, f46);
                                                                                        } else {
                                                                                            path.rMoveTo(f45, f46);
                                                                                            f38 = f40;
                                                                                            f37 = f39;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    i11 = i16;
                                                                                    f19 = f40;
                                                                                    int i23 = i11 + 0;
                                                                                    float f47 = fArr2[i23];
                                                                                    int i24 = i11 + 1;
                                                                                    path.rLineTo(f47, fArr2[i24]);
                                                                                    f39 += fArr2[i23];
                                                                                    f20 = fArr2[i24];
                                                                                }
                                                                            } else {
                                                                                i11 = i16;
                                                                                float f48 = f40;
                                                                                float f49 = f39;
                                                                                if (c12 != 'q' && c12 != 't' && c12 != 'Q' && c12 != 'T') {
                                                                                    f25 = f49;
                                                                                    f26 = f48;
                                                                                } else {
                                                                                    f25 = (f49 * 2.0f) - f33;
                                                                                    f26 = (f48 * 2.0f) - f34;
                                                                                }
                                                                                int i25 = i11 + 0;
                                                                                int i26 = i11 + 1;
                                                                                path.quadTo(f25, f26, fArr2[i25], fArr2[i26]);
                                                                                f34 = f26;
                                                                                f33 = f25;
                                                                                c10 = c13;
                                                                                aVar = aVar2;
                                                                                i12 = i15;
                                                                                f39 = fArr2[i25];
                                                                                f40 = fArr2[i26];
                                                                            }
                                                                        } else {
                                                                            i11 = i16;
                                                                            float f50 = f40;
                                                                            float f51 = f39;
                                                                            if (c12 != 'c' && c12 != 's' && c12 != 'C' && c12 != 'S') {
                                                                                f24 = f51;
                                                                                f23 = f50;
                                                                            } else {
                                                                                f23 = (f50 * 2.0f) - f34;
                                                                                f24 = (f51 * 2.0f) - f33;
                                                                            }
                                                                            int i27 = i11 + 0;
                                                                            int i28 = i11 + 1;
                                                                            int i29 = i11 + 2;
                                                                            int i30 = i11 + 3;
                                                                            path.cubicTo(f24, f23, fArr2[i27], fArr2[i28], fArr2[i29], fArr2[i30]);
                                                                            float f52 = fArr2[i27];
                                                                            float f53 = fArr2[i28];
                                                                            f18 = fArr2[i29];
                                                                            f17 = fArr2[i30];
                                                                            f33 = f52;
                                                                            f34 = f53;
                                                                            f39 = f18;
                                                                            f40 = f17;
                                                                        }
                                                                    } else {
                                                                        i11 = i16;
                                                                        f21 = fArr2[i11 + 0];
                                                                        f22 = fArr2[i11 + 1];
                                                                        if (i11 > 0) {
                                                                            path.lineTo(f21, f22);
                                                                        } else {
                                                                            path.moveTo(f21, f22);
                                                                            f37 = f21;
                                                                            f38 = f22;
                                                                        }
                                                                    }
                                                                    f39 = f37;
                                                                    f40 = f38;
                                                                } else {
                                                                    i11 = i16;
                                                                    int i31 = i11 + 0;
                                                                    int i32 = i11 + 1;
                                                                    path.lineTo(fArr2[i31], fArr2[i32]);
                                                                    f21 = fArr2[i31];
                                                                    f22 = fArr2[i32];
                                                                }
                                                                f39 = f21;
                                                                f40 = f22;
                                                            } else {
                                                                i11 = i16;
                                                                f19 = f40;
                                                                int i33 = i11 + 0;
                                                                path.rLineTo(0.0f, fArr2[i33]);
                                                                f20 = fArr2[i33];
                                                            }
                                                            f40 = f19 + f20;
                                                        } else {
                                                            i11 = i16;
                                                            f12 = f40;
                                                            float f54 = f39;
                                                            int i34 = i11 + 0;
                                                            float f55 = fArr2[i34];
                                                            int i35 = i11 + 1;
                                                            int i36 = i11 + 2;
                                                            int i37 = i11 + 3;
                                                            path.rQuadTo(f55, fArr2[i35], fArr2[i36], fArr2[i37]);
                                                            f13 = fArr2[i34] + f54;
                                                            f14 = fArr2[i35] + f12;
                                                            float f56 = f54 + fArr2[i36];
                                                            float f57 = fArr2[i37];
                                                            f15 = f56;
                                                            f16 = f57;
                                                        }
                                                    } else {
                                                        i11 = i16;
                                                        int i38 = i11 + 0;
                                                        path.rLineTo(fArr2[i38], 0.0f);
                                                        f39 += fArr2[i38];
                                                    }
                                                    c10 = c13;
                                                    aVar = aVar2;
                                                    i12 = i15;
                                                } else {
                                                    i11 = i16;
                                                    f12 = f40;
                                                    float f58 = f39;
                                                    int i39 = i11 + 2;
                                                    int i40 = i11 + 3;
                                                    int i41 = i11 + 4;
                                                    int i42 = i11 + 5;
                                                    path.rCubicTo(fArr2[i11 + 0], fArr2[i11 + 1], fArr2[i39], fArr2[i40], fArr2[i41], fArr2[i42]);
                                                    f13 = fArr2[i39] + f58;
                                                    f14 = fArr2[i40] + f12;
                                                    f15 = f58 + fArr2[i41];
                                                    f16 = fArr2[i42];
                                                }
                                                f17 = f12 + f16;
                                                f33 = f13;
                                                f34 = f14;
                                                f18 = f15;
                                                f39 = f18;
                                                f40 = f17;
                                                c10 = c13;
                                                aVar = aVar2;
                                                i12 = i15;
                                            } else {
                                                i11 = i16;
                                                float f59 = f40;
                                                float f60 = f39;
                                                int i43 = i11 + 5;
                                                float f61 = fArr2[i43] + f60;
                                                int i44 = i11 + 6;
                                                float f62 = fArr2[i44] + f59;
                                                float f63 = fArr2[i11 + 0];
                                                float f64 = fArr2[i11 + 1];
                                                float f65 = fArr2[i11 + 2];
                                                if (fArr2[i11 + 3] != 0.0f) {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (fArr2[i11 + 4] != 0.0f) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                c10 = c13;
                                                aVar = aVar2;
                                                i12 = i15;
                                                a(path, f60, f59, f61, f62, f63, f64, f65, z12, z13);
                                                f39 = f60 + fArr2[i43];
                                                f40 = f59 + fArr2[i44];
                                            }
                                        } else {
                                            i11 = i16;
                                            c10 = c13;
                                            aVar = aVar2;
                                            i12 = i15;
                                            int i45 = i11 + 0;
                                            path.lineTo(f39, fArr2[i45]);
                                            f40 = fArr2[i45];
                                        }
                                    } else {
                                        i11 = i16;
                                        c10 = c13;
                                        aVar = aVar2;
                                        i12 = i15;
                                        int i46 = i11 + 0;
                                        int i47 = i11 + 1;
                                        int i48 = i11 + 2;
                                        int i49 = i11 + 3;
                                        path.quadTo(fArr2[i46], fArr2[i47], fArr2[i48], fArr2[i49]);
                                        f10 = fArr2[i46];
                                        f11 = fArr2[i47];
                                        f39 = fArr2[i48];
                                        f40 = fArr2[i49];
                                    }
                                } else {
                                    i11 = i16;
                                    c10 = c13;
                                    aVar = aVar2;
                                    i12 = i15;
                                    int i50 = i11 + 0;
                                    path.lineTo(fArr2[i50], f40);
                                    f39 = fArr2[i50];
                                }
                                i16 = i11 + i10;
                                aVar2 = aVar;
                                c12 = c10;
                                c13 = c12;
                                i15 = i12;
                                c11 = 'm';
                                i14 = 0;
                            } else {
                                i11 = i16;
                                c10 = c13;
                                aVar = aVar2;
                                i12 = i15;
                                int i51 = i11 + 2;
                                int i52 = i11 + 3;
                                int i53 = i11 + 4;
                                int i54 = i11 + 5;
                                path.cubicTo(fArr2[i11 + 0], fArr2[i11 + 1], fArr2[i51], fArr2[i52], fArr2[i53], fArr2[i54]);
                                float f66 = fArr2[i53];
                                float f67 = fArr2[i54];
                                f10 = fArr2[i51];
                                f39 = f66;
                                f40 = f67;
                                f11 = fArr2[i52];
                            }
                            f33 = f10;
                            f34 = f11;
                            i16 = i11 + i10;
                            aVar2 = aVar;
                            c12 = c10;
                            c13 = c12;
                            i15 = i12;
                            c11 = 'm';
                            i14 = 0;
                        } else {
                            i11 = i16;
                            float f68 = f40;
                            float f69 = f39;
                            c10 = c13;
                            aVar = aVar2;
                            i12 = i15;
                            int i55 = i11 + 5;
                            float f70 = fArr2[i55];
                            int i56 = i11 + 6;
                            float f71 = fArr2[i56];
                            float f72 = fArr2[i11 + 0];
                            float f73 = fArr2[i11 + 1];
                            float f74 = fArr2[i11 + 2];
                            if (fArr2[i11 + 3] != 0.0f) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (fArr2[i11 + 4] != 0.0f) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            a(path, f69, f68, f70, f71, f72, f73, f74, z10, z11);
                            f39 = fArr2[i55];
                            f40 = fArr2[i56];
                        }
                        f34 = f40;
                        f33 = f39;
                        i16 = i11 + i10;
                        aVar2 = aVar;
                        c12 = c10;
                        c13 = c12;
                        i15 = i12;
                        c11 = 'm';
                        i14 = 0;
                    }
                }
                int i57 = i15;
                int i58 = i14;
                fArr[i58] = f39;
                fArr[1] = f40;
                fArr[2] = f33;
                fArr[3] = f34;
                fArr[4] = f37;
                fArr[5] = f38;
                i15 = i57 + 1;
                i13 = 6;
                c11 = 'm';
                i14 = i58;
                c12 = aVarArr[i57].f23019a;
                aVarArr2 = aVarArr;
            }
        }

        public a(a aVar) {
            this.f23019a = aVar.f23019a;
            float[] fArr = aVar.f23020b;
            this.f23020b = d.b(fArr, fArr.length);
        }
    }
}
