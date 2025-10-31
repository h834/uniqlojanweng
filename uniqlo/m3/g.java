package m3;

import androidx.fragment.app.x;
import d2.p;
import d2.q;
import d2.y;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import xd.n0;
import xd.t;

/* compiled from: Id3Decoder.java */
/* loaded from: classes.dex */
public final class g extends x {

    /* renamed from: b, reason: collision with root package name */
    public static final a2.j f23084b = new a2.j(10);

    /* renamed from: a, reason: collision with root package name */
    public final a f23085a;

    /* compiled from: Id3Decoder.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    /* compiled from: Id3Decoder.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f23086a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f23087b;

        /* renamed from: c, reason: collision with root package name */
        public final int f23088c;

        public b(int i10, int i11, boolean z10) {
            this.f23086a = i10;
            this.f23087b = z10;
            this.f23088c = i11;
        }
    }

    public g(a2.j jVar) {
        this.f23085a = jVar;
    }

    public static m3.a h(int i10, int i11, q qVar) {
        int u;
        String str;
        byte[] copyOfRange;
        int v4 = qVar.v();
        Charset r10 = r(v4);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        qVar.d(bArr, 0, i12);
        if (i11 == 2) {
            String str2 = "image/" + fe.b.p(new String(bArr, 0, 3, wd.d.f34169b));
            if ("image/jpg".equals(str2)) {
                str2 = "image/jpeg";
            }
            str = str2;
            u = 2;
        } else {
            u = u(bArr, 0);
            String p10 = fe.b.p(new String(bArr, 0, u, wd.d.f34169b));
            if (p10.indexOf(47) == -1) {
                str = "image/".concat(p10);
            } else {
                str = p10;
            }
        }
        int i13 = bArr[u + 1] & 255;
        int i14 = u + 2;
        int t7 = t(bArr, i14, v4);
        String str3 = new String(bArr, i14, t7 - i14, r10);
        int q10 = q(v4) + t7;
        if (i12 <= q10) {
            copyOfRange = y.f11366f;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, q10, i12);
        }
        return new m3.a(i13, str, str3, copyOfRange);
    }

    public static c i(q qVar, int i10, int i11, boolean z10, int i12, a aVar) {
        long j10;
        long j11;
        int i13 = qVar.f11344b;
        int u = u(qVar.f11343a, i13);
        String str = new String(qVar.f11343a, i13, u - i13, wd.d.f34169b);
        qVar.G(u + 1);
        int f10 = qVar.f();
        int f11 = qVar.f();
        long w10 = qVar.w();
        if (w10 == 4294967295L) {
            j10 = -1;
        } else {
            j10 = w10;
        }
        long w11 = qVar.w();
        if (w11 == 4294967295L) {
            j11 = -1;
        } else {
            j11 = w11;
        }
        ArrayList arrayList = new ArrayList();
        int i14 = i13 + i10;
        while (qVar.f11344b < i14) {
            h l10 = l(i11, qVar, z10, i12, aVar);
            if (l10 != null) {
                arrayList.add(l10);
            }
        }
        return new c(str, f10, f11, j10, j11, (h[]) arrayList.toArray(new h[0]));
    }

    public static d j(q qVar, int i10, int i11, boolean z10, int i12, a aVar) {
        boolean z11;
        boolean z12;
        int i13 = qVar.f11344b;
        int u = u(qVar.f11343a, i13);
        String str = new String(qVar.f11343a, i13, u - i13, wd.d.f34169b);
        qVar.G(u + 1);
        int v4 = qVar.v();
        if ((v4 & 2) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((v4 & 1) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        int v10 = qVar.v();
        String[] strArr = new String[v10];
        for (int i14 = 0; i14 < v10; i14++) {
            int i15 = qVar.f11344b;
            int u10 = u(qVar.f11343a, i15);
            strArr[i14] = new String(qVar.f11343a, i15, u10 - i15, wd.d.f34169b);
            qVar.G(u10 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i16 = i13 + i10;
        while (qVar.f11344b < i16) {
            h l10 = l(i11, qVar, z10, i12, aVar);
            if (l10 != null) {
                arrayList.add(l10);
            }
        }
        return new d(str, z11, z12, strArr, (h[]) arrayList.toArray(new h[0]));
    }

    public static e k(int i10, q qVar) {
        if (i10 < 4) {
            return null;
        }
        int v4 = qVar.v();
        Charset r10 = r(v4);
        byte[] bArr = new byte[3];
        qVar.d(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        qVar.d(bArr2, 0, i11);
        int t7 = t(bArr2, 0, v4);
        String str2 = new String(bArr2, 0, t7, r10);
        int q10 = q(v4) + t7;
        return new e(str, str2, o(bArr2, q10, t(bArr2, q10, v4), r10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0248, code lost:
    
        if (r12 == 67) goto L160;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02b9 A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #0 {all -> 0x0163, blocks: (B:76:0x0138, B:78:0x02b9, B:85:0x016a, B:88:0x0172, B:97:0x019d, B:99:0x01d0, B:107:0x01fe, B:109:0x0213, B:110:0x021a, B:111:0x0216, B:120:0x0231, B:127:0x024a, B:134:0x025c, B:140:0x026b, B:146:0x0285, B:154:0x02a3, B:155:0x02a8), top: B:68:0x012a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h l(int i10, q qVar, boolean z10, int i11, a aVar) {
        int i12;
        int x10;
        int i13;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        h bVar;
        byte[] copyOfRange;
        boolean z20;
        int v4 = qVar.v();
        int v10 = qVar.v();
        int v11 = qVar.v();
        if (i10 >= 3) {
            i12 = qVar.v();
        } else {
            i12 = 0;
        }
        if (i10 == 4) {
            x10 = qVar.y();
            if (!z10) {
                x10 = (((x10 >> 24) & 255) << 21) | (x10 & 255) | (((x10 >> 8) & 255) << 7) | (((x10 >> 16) & 255) << 14);
            }
        } else if (i10 == 3) {
            x10 = qVar.y();
        } else {
            x10 = qVar.x();
        }
        if (i10 >= 3) {
            i13 = qVar.A();
        } else {
            i13 = 0;
        }
        if (v4 == 0 && v10 == 0 && v11 == 0 && i12 == 0 && x10 == 0 && i13 == 0) {
            qVar.G(qVar.f11345c);
            return null;
        }
        int i14 = qVar.f11344b + x10;
        if (i14 > qVar.f11345c) {
            d2.k.f("Id3Decoder", "Frame size exceeds remaining tag data");
            qVar.G(qVar.f11345c);
            return null;
        }
        if (aVar != null) {
            switch (((a2.j) aVar).f152a) {
                default:
                    if ((v4 == 67 && v10 == 79 && v11 == 77 && (i12 == 77 || i10 == 2)) || (v4 == 77 && v10 == 76 && v11 == 76 && (i12 == 84 || i10 == 2))) {
                        z20 = true;
                        break;
                    }
                case 10:
                    z20 = false;
                    break;
            }
            if (!z20) {
                qVar.G(i14);
                return null;
            }
        }
        if (i10 == 3) {
            if ((i13 & 128) != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if ((i13 & 64) != 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((i13 & 32) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            z14 = z12;
        } else {
            if (i10 == 4) {
                if ((i13 & 64) != 0) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if ((i13 & 8) != 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if ((i13 & 4) != 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if ((i13 & 2) != 0) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if ((i13 & 1) != 0) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (z16 && !z17) {
                    if (z15) {
                        x10--;
                        qVar.H(1);
                    }
                    if (z19) {
                        x10 -= 4;
                        qVar.H(4);
                    }
                    if (z18) {
                        x10 = v(x10, qVar);
                    }
                    int i15 = x10;
                    int i16 = 84;
                    try {
                        if (v4 == 84) {
                            if (v10 == 88 && v11 == 88 && (i10 == 2 || i12 == 88)) {
                                if (i15 >= 1) {
                                    int v12 = qVar.v();
                                    int i17 = i15 - 1;
                                    byte[] bArr = new byte[i17];
                                    qVar.d(bArr, 0, i17);
                                    int t7 = t(bArr, 0, v12);
                                    bVar = new l("TXXX", new String(bArr, 0, t7, r(v12)), p(bArr, v12, q(v12) + t7));
                                    if (bVar == null) {
                                        d2.k.f("Id3Decoder", "Failed to decode frame: id=" + s(i10, v4, v10, v11, i12) + ", frameSize=" + i15);
                                    }
                                    qVar.G(i14);
                                    return bVar;
                                }
                                bVar = null;
                                if (bVar == null) {
                                }
                                qVar.G(i14);
                                return bVar;
                            }
                            i16 = 84;
                        }
                        if (v4 == i16) {
                            String s10 = s(i10, v4, v10, v11, i12);
                            if (i15 >= 1) {
                                int v13 = qVar.v();
                                int i18 = i15 - 1;
                                byte[] bArr2 = new byte[i18];
                                qVar.d(bArr2, 0, i18);
                                bVar = new l(s10, null, p(bArr2, v13, 0));
                                if (bVar == null) {
                                }
                                qVar.G(i14);
                                return bVar;
                            }
                            bVar = null;
                            if (bVar == null) {
                            }
                            qVar.G(i14);
                            return bVar;
                        }
                        if (v4 == 87 && v10 == 88 && v11 == 88 && (i10 == 2 || i12 == 88)) {
                            if (i15 >= 1) {
                                int v14 = qVar.v();
                                int i19 = i15 - 1;
                                byte[] bArr3 = new byte[i19];
                                qVar.d(bArr3, 0, i19);
                                int t10 = t(bArr3, 0, v14);
                                String str = new String(bArr3, 0, t10, r(v14));
                                int q10 = q(v14) + t10;
                                bVar = new m("WXXX", str, o(bArr3, q10, u(bArr3, q10), wd.d.f34169b));
                            }
                            bVar = null;
                        } else if (v4 == 87) {
                            String s11 = s(i10, v4, v10, v11, i12);
                            byte[] bArr4 = new byte[i15];
                            qVar.d(bArr4, 0, i15);
                            bVar = new m(s11, null, new String(bArr4, 0, u(bArr4, 0), wd.d.f34169b));
                        } else if (v4 == 80 && v10 == 82 && v11 == 73 && i12 == 86) {
                            byte[] bArr5 = new byte[i15];
                            qVar.d(bArr5, 0, i15);
                            int u = u(bArr5, 0);
                            String str2 = new String(bArr5, 0, u, wd.d.f34169b);
                            int i20 = u + 1;
                            if (i15 <= i20) {
                                copyOfRange = y.f11366f;
                            } else {
                                copyOfRange = Arrays.copyOfRange(bArr5, i20, i15);
                            }
                            bVar = new k(str2, copyOfRange);
                        } else if (v4 == 71 && v10 == 69 && v11 == 79 && (i12 == 66 || i10 == 2)) {
                            bVar = m(i15, qVar);
                        } else if (i10 == 2) {
                            if (v4 == 80 && v10 == 73 && v11 == 67) {
                                bVar = h(i15, i10, qVar);
                            }
                            if (v4 != 67 && v10 == 79 && v11 == 77 && (i12 == 77 || i10 == 2)) {
                                bVar = k(i15, qVar);
                            } else if (v4 != 67 && v10 == 72 && v11 == 65 && i12 == 80) {
                                bVar = i(qVar, i15, i10, z10, i11, aVar);
                            } else if (v4 != 67 && v10 == 84 && v11 == 79 && i12 == 67) {
                                bVar = j(qVar, i15, i10, z10, i11, aVar);
                            } else if (v4 != 77 && v10 == 76 && v11 == 76 && i12 == 84) {
                                bVar = n(i15, qVar);
                            } else {
                                String s12 = s(i10, v4, v10, v11, i12);
                                byte[] bArr6 = new byte[i15];
                                qVar.d(bArr6, 0, i15);
                                bVar = new m3.b(s12, bArr6);
                            }
                        } else {
                            if (v4 == 65) {
                                if (v10 == 80) {
                                    if (v11 == 73) {
                                    }
                                }
                            }
                            if (v4 != 67) {
                            }
                            if (v4 != 67) {
                            }
                            if (v4 != 67) {
                            }
                            if (v4 != 77) {
                            }
                            String s122 = s(i10, v4, v10, v11, i12);
                            byte[] bArr62 = new byte[i15];
                            qVar.d(bArr62, 0, i15);
                            bVar = new m3.b(s122, bArr62);
                        }
                        if (bVar == null) {
                        }
                        qVar.G(i14);
                        return bVar;
                    } catch (Throwable th2) {
                        qVar.G(i14);
                        throw th2;
                    }
                }
                d2.k.f("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
                qVar.G(i14);
                return null;
            }
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        z18 = false;
        boolean z21 = z12;
        z15 = z11;
        z19 = z14;
        z17 = z13;
        z16 = z21;
        if (z16) {
        }
        d2.k.f("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
        qVar.G(i14);
        return null;
    }

    public static f m(int i10, q qVar) {
        byte[] copyOfRange;
        int v4 = qVar.v();
        Charset r10 = r(v4);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        qVar.d(bArr, 0, i11);
        int u = u(bArr, 0);
        String str = new String(bArr, 0, u, wd.d.f34169b);
        int i12 = u + 1;
        int t7 = t(bArr, i12, v4);
        String o10 = o(bArr, i12, t7, r10);
        int q10 = q(v4) + t7;
        int t10 = t(bArr, q10, v4);
        String o11 = o(bArr, q10, t10, r10);
        int q11 = q(v4) + t10;
        if (i11 <= q11) {
            copyOfRange = y.f11366f;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, q11, i11);
        }
        return new f(str, o10, o11, copyOfRange);
    }

    public static j n(int i10, q qVar) {
        int A = qVar.A();
        int x10 = qVar.x();
        int x11 = qVar.x();
        int v4 = qVar.v();
        int v10 = qVar.v();
        p pVar = new p();
        pVar.j(qVar.f11343a, qVar.f11345c);
        pVar.k(qVar.f11344b * 8);
        int i11 = ((i10 - 10) * 8) / (v4 + v10);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int g4 = pVar.g(v4);
            int g10 = pVar.g(v10);
            iArr[i12] = g4;
            iArr2[i12] = g10;
        }
        return new j(A, x10, x11, iArr, iArr2);
    }

    public static String o(byte[] bArr, int i10, int i11, Charset charset) {
        if (i11 > i10 && i11 <= bArr.length) {
            return new String(bArr, i10, i11 - i10, charset);
        }
        return "";
    }

    public static n0 p(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return t.w("");
        }
        t.b bVar = t.f35504b;
        t.a aVar = new t.a();
        int t7 = t(bArr, i11, i10);
        while (i11 < t7) {
            aVar.b(new String(bArr, i11, t7 - i11, r(i10)));
            i11 = q(i10) + t7;
            t7 = t(bArr, i11, i10);
        }
        n0 e10 = aVar.e();
        if (e10.isEmpty()) {
            return t.w("");
        }
        return e10;
    }

    public static int q(int i10) {
        if (i10 != 0 && i10 != 3) {
            return 2;
        }
        return 1;
    }

    public static Charset r(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return wd.d.f34169b;
                }
                return wd.d.f34170c;
            }
            return wd.d.f34171d;
        }
        return wd.d.f34173f;
    }

    public static String s(int i10, int i11, int i12, int i13, int i14) {
        if (i10 == 2) {
            return String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }
        return String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    public static int t(byte[] bArr, int i10, int i11) {
        int u = u(bArr, i10);
        if (i11 != 0 && i11 != 3) {
            while (u < bArr.length - 1) {
                if ((u - i10) % 2 == 0 && bArr[u + 1] == 0) {
                    return u;
                }
                u = u(bArr, u + 1);
            }
            return bArr.length;
        }
        return u;
    }

    public static int u(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    public static int v(int i10, q qVar) {
        byte[] bArr = qVar.f11343a;
        int i11 = qVar.f11344b;
        int i12 = i11;
        while (true) {
            int i13 = i12 + 1;
            if (i13 < i11 + i10) {
                if ((bArr[i12] & 255) == 255 && bArr[i13] == 0) {
                    System.arraycopy(bArr, i12 + 2, bArr, i13, (i10 - (i12 - i11)) - 2);
                    i10--;
                }
                i12 = i13;
            } else {
                return i10;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if ((r10 & 1) != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0083, code lost:
    
        if ((r10 & 128) != 0) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean w(q qVar, int i10, int i11, boolean z10) {
        int x10;
        long x11;
        int i12;
        int i13;
        int i14 = qVar.f11344b;
        while (true) {
            try {
                boolean z11 = true;
                if (qVar.f11345c - qVar.f11344b < i11) {
                    return true;
                }
                if (i10 >= 3) {
                    x10 = qVar.f();
                    x11 = qVar.w();
                    i12 = qVar.A();
                } else {
                    x10 = qVar.x();
                    x11 = qVar.x();
                    i12 = 0;
                }
                if (x10 == 0 && x11 == 0 && i12 == 0) {
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & x11) != 0) {
                        return false;
                    }
                    x11 = (((x11 >> 24) & 255) << 21) | (x11 & 255) | (((x11 >> 8) & 255) << 7) | (((x11 >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    if ((i12 & 64) != 0) {
                        i13 = 1;
                    } else {
                        i13 = 0;
                    }
                } else {
                    if (i10 == 3) {
                        if ((i12 & 32) != 0) {
                            i13 = 1;
                        } else {
                            i13 = 0;
                        }
                    } else {
                        i13 = 0;
                        z11 = false;
                    }
                    if (z11) {
                        i13 += 4;
                    }
                    if (x11 < i13) {
                        return false;
                    }
                    if (qVar.f11345c - qVar.f11344b < x11) {
                        return false;
                    }
                    qVar.H((int) x11);
                }
            } finally {
                qVar.G(i14);
            }
        }
    }

    @Override // androidx.fragment.app.x
    public final androidx.media3.common.m c(h3.b bVar, ByteBuffer byteBuffer) {
        return g(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final androidx.media3.common.m g(byte[] bArr, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        b bVar;
        boolean z14;
        ArrayList arrayList = new ArrayList();
        q qVar = new q(bArr, i10);
        int i11 = 10;
        boolean z15 = true;
        if (qVar.f11345c - qVar.f11344b < 10) {
            d2.k.f("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int x10 = qVar.x();
            if (x10 != 4801587) {
                d2.k.f("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(x10)));
            } else {
                int v4 = qVar.v();
                qVar.H(1);
                int v10 = qVar.v();
                int u = qVar.u();
                if (v4 == 2) {
                    if ((v10 & 64) != 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        d2.k.f("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                    }
                    if (v4 >= 4 && (v10 & 128) != 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    bVar = new b(v4, u, z13);
                } else {
                    if (v4 == 3) {
                        if ((v10 & 64) != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            int f10 = qVar.f();
                            qVar.H(f10);
                            u -= f10 + 4;
                        }
                    } else if (v4 == 4) {
                        if ((v10 & 64) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            int u10 = qVar.u();
                            qVar.H(u10 - 4);
                            u -= u10;
                        }
                        if ((v10 & 16) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            u -= 10;
                        }
                    } else {
                        androidx.activity.b.n("Skipped ID3 tag with unsupported majorVersion=", v4, "Id3Decoder");
                    }
                    if (v4 >= 4) {
                    }
                    z13 = false;
                    bVar = new b(v4, u, z13);
                }
                if (bVar != null) {
                    return null;
                }
                int i12 = qVar.f11344b;
                int i13 = bVar.f23086a;
                if (i13 == 2) {
                    i11 = 6;
                }
                int i14 = bVar.f23088c;
                if (bVar.f23087b) {
                    i14 = v(i14, qVar);
                }
                qVar.F(i12 + i14);
                if (!w(qVar, i13, i11, false)) {
                    if (i13 != 4 || !w(qVar, 4, i11, true)) {
                        androidx.activity.b.n("Failed to validate ID3 tag with majorVersion=", i13, "Id3Decoder");
                        return null;
                    }
                } else {
                    z15 = false;
                }
                while (qVar.f11345c - qVar.f11344b >= i11) {
                    h l10 = l(i13, qVar, z15, i11, this.f23085a);
                    if (l10 != null) {
                        arrayList.add(l10);
                    }
                }
                return new androidx.media3.common.m(arrayList);
            }
        }
        bVar = null;
        if (bVar != null) {
        }
    }
}
