package f6;

import f6.c;
import java.io.EOFException;
import mt.g;
import mt.j;
import mt.k;
import mt.x;

/* compiled from: JsonUtf8Reader.java */
/* loaded from: classes.dex */
public final class d extends c {

    /* renamed from: t, reason: collision with root package name */
    public static final k f13600t;
    public static final k u;

    /* renamed from: v, reason: collision with root package name */
    public static final k f13601v;

    /* renamed from: f, reason: collision with root package name */
    public final j f13602f;

    /* renamed from: i, reason: collision with root package name */
    public final g f13603i;

    /* renamed from: p, reason: collision with root package name */
    public int f13604p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f13605q;

    /* renamed from: r, reason: collision with root package name */
    public int f13606r;

    /* renamed from: s, reason: collision with root package name */
    public String f13607s;

    static {
        k kVar = k.f23745d;
        f13600t = k.a.c("'\\");
        u = k.a.c("\"\\");
        f13601v = k.a.c("{}[]:, \n\t\r\f/\\;#=");
        k.a.c("\n\r");
        k.a.c("*/");
    }

    public d(x xVar) {
        this.f13602f = xVar;
        this.f13603i = xVar.f23773b;
        t0(6);
    }

    @Override // f6.c
    public final void B0() {
        int i10 = 0;
        do {
            int i11 = this.f13604p;
            if (i11 == 0) {
                i11 = I0();
            }
            if (i11 == 3) {
                t0(1);
            } else if (i11 == 1) {
                t0(3);
            } else {
                if (i11 == 4) {
                    i10--;
                    if (i10 >= 0) {
                        this.f13594a--;
                    } else {
                        throw new a("Expected a value but was " + s0() + " at path " + d0());
                    }
                } else if (i11 == 2) {
                    i10--;
                    if (i10 >= 0) {
                        this.f13594a--;
                    } else {
                        throw new a("Expected a value but was " + s0() + " at path " + d0());
                    }
                } else {
                    g gVar = this.f13603i;
                    if (i11 != 14 && i11 != 10) {
                        if (i11 != 9 && i11 != 13) {
                            if (i11 != 8 && i11 != 12) {
                                if (i11 == 17) {
                                    gVar.skip(this.f13606r);
                                } else if (i11 == 18) {
                                    throw new a("Expected a value but was " + s0() + " at path " + d0());
                                }
                            } else {
                                Q0(f13600t);
                            }
                        } else {
                            Q0(u);
                        }
                    } else {
                        long P = this.f13602f.P(f13601v);
                        if (P == -1) {
                            P = gVar.f23741b;
                        }
                        gVar.skip(P);
                    }
                }
                this.f13604p = 0;
            }
            i10++;
            this.f13604p = 0;
        } while (i10 != 0);
        int[] iArr = this.f13597d;
        int i12 = this.f13594a;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f13596c[i12 - 1] = "null";
    }

    @Override // f6.c
    public final void C() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 4) {
            int i11 = this.f13594a - 1;
            this.f13594a = i11;
            int[] iArr = this.f13597d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f13604p = 0;
            return;
        }
        throw new a("Expected END_ARRAY but was " + s0() + " at path " + d0());
    }

    public final void H0() {
        G0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01be, code lost:
    
        if (r4 != 7) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c0, code lost:
    
        r17.f13606r = r3;
        r8 = 17;
        r17.f13604p = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0193, code lost:
    
        if (K0(r1) != false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0195, code lost:
    
        if (r4 != 2) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0197, code lost:
    
        if (r6 == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x019d, code lost:
    
        if (r10 != Long.MIN_VALUE) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019f, code lost:
    
        if (r7 == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a5, code lost:
    
        if (r10 != 0) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a7, code lost:
    
        if (r7 != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a9, code lost:
    
        if (r7 == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ac, code lost:
    
        r10 = -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ad, code lost:
    
        r17.f13605q = r10;
        r5.skip(r3);
        r8 = 16;
        r17.f13604p = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b8, code lost:
    
        if (r4 == 2) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01bb, code lost:
    
        if (r4 == 4) goto L149;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int I0() {
        boolean z10;
        int M0;
        int i10;
        String str;
        String str2;
        int i11;
        byte m02;
        int i12;
        j jVar;
        char c10;
        boolean z11;
        int[] iArr = this.f13595b;
        int i13 = this.f13594a;
        int i14 = iArr[i13 - 1];
        g gVar = this.f13603i;
        boolean z12 = true;
        if (i14 == 1) {
            iArr[i13 - 1] = 2;
        } else if (i14 == 2) {
            int M02 = M0(true);
            gVar.readByte();
            if (M02 != 44) {
                if (M02 != 59) {
                    if (M02 == 93) {
                        this.f13604p = 4;
                        return 4;
                    }
                    G0("Unterminated array");
                    throw null;
                }
                H0();
                throw null;
            }
        } else if (i14 != 3 && i14 != 5) {
            if (i14 == 4) {
                iArr[i13 - 1] = 5;
                int M03 = M0(true);
                gVar.readByte();
                if (M03 != 58) {
                    if (M03 != 61) {
                        G0("Expected ':'");
                        throw null;
                    }
                    H0();
                    throw null;
                }
            } else if (i14 == 6) {
                iArr[i13 - 1] = 7;
            } else {
                if (i14 == 7) {
                    if (M0(false) == -1) {
                        this.f13604p = 18;
                        return 18;
                    }
                    H0();
                    throw null;
                }
                if (i14 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                M0 = M0(true);
                if (M0 == 34) {
                    if (M0 != 39) {
                        if (M0 != 44 && M0 != 59) {
                            if (M0 != 91) {
                                if (M0 != 93) {
                                    if (M0 != 123) {
                                        byte m03 = gVar.m0(0L);
                                        j jVar2 = this.f13602f;
                                        if (m03 != 116 && m03 != 84) {
                                            if (m03 != 102 && m03 != 70) {
                                                if (m03 == 110 || m03 == 78) {
                                                    str = "null";
                                                    str2 = "NULL";
                                                    i11 = 7;
                                                }
                                                i11 = 0;
                                                if (i11 == 0) {
                                                    return i11;
                                                }
                                                long j10 = 0;
                                                boolean z13 = true;
                                                int i15 = 0;
                                                char c11 = 0;
                                                boolean z14 = false;
                                                while (true) {
                                                    int i16 = i15 + 1;
                                                    if (!jVar2.request(i16)) {
                                                        break;
                                                    }
                                                    byte m04 = gVar.m0(i15);
                                                    if (m04 != 43) {
                                                        if (m04 != 69 && m04 != 101) {
                                                            if (m04 != 45) {
                                                                if (m04 != 46) {
                                                                    if (m04 < 48 || m04 > 57) {
                                                                        break;
                                                                    }
                                                                    if (c11 != z12 && c11 != 0) {
                                                                        if (c11 == 2) {
                                                                            if (j10 == 0) {
                                                                                break;
                                                                            }
                                                                            jVar = jVar2;
                                                                            long j11 = (10 * j10) - (m04 - 48);
                                                                            if (j10 <= -922337203685477580L && (j10 != -922337203685477580L || j11 >= j10)) {
                                                                                z11 = false;
                                                                            } else {
                                                                                z11 = true;
                                                                            }
                                                                            z13 = z11 & z13;
                                                                            j10 = j11;
                                                                        } else {
                                                                            jVar = jVar2;
                                                                            if (c11 == 3) {
                                                                                c11 = 4;
                                                                            } else if (c11 == 5 || c11 == 6) {
                                                                                c11 = 7;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        jVar = jVar2;
                                                                        j10 = -(m04 - 48);
                                                                        c11 = 2;
                                                                    }
                                                                    i15 = i16;
                                                                    jVar2 = jVar;
                                                                    z12 = true;
                                                                } else {
                                                                    jVar = jVar2;
                                                                    if (c11 != 2) {
                                                                        break;
                                                                    }
                                                                    c11 = 3;
                                                                    i15 = i16;
                                                                    jVar2 = jVar;
                                                                    z12 = true;
                                                                }
                                                            } else {
                                                                jVar = jVar2;
                                                                c10 = 6;
                                                                if (c11 == 0) {
                                                                    c11 = 1;
                                                                    z14 = true;
                                                                    i15 = i16;
                                                                    jVar2 = jVar;
                                                                    z12 = true;
                                                                } else {
                                                                    if (c11 != 5) {
                                                                        break;
                                                                    }
                                                                    c11 = c10;
                                                                    i15 = i16;
                                                                    jVar2 = jVar;
                                                                    z12 = true;
                                                                }
                                                            }
                                                        } else {
                                                            jVar = jVar2;
                                                            if (c11 != 2 && c11 != 4) {
                                                                break;
                                                            }
                                                            c11 = 5;
                                                            i15 = i16;
                                                            jVar2 = jVar;
                                                            z12 = true;
                                                        }
                                                        if (i12 == 0) {
                                                            return i12;
                                                        }
                                                        if (!K0(gVar.m0(0L))) {
                                                            G0("Expected value");
                                                            throw null;
                                                        }
                                                        H0();
                                                        throw null;
                                                    }
                                                    jVar = jVar2;
                                                    c10 = 6;
                                                    if (c11 != 5) {
                                                        break;
                                                    }
                                                    c11 = c10;
                                                    i15 = i16;
                                                    jVar2 = jVar;
                                                    z12 = true;
                                                }
                                                i12 = 0;
                                                if (i12 == 0) {
                                                }
                                            } else {
                                                str = "false";
                                                str2 = "FALSE";
                                                i11 = 6;
                                            }
                                        } else {
                                            str = "true";
                                            str2 = "TRUE";
                                            i11 = 5;
                                        }
                                        int length = str.length();
                                        int i17 = 1;
                                        while (true) {
                                            if (i17 < length) {
                                                int i18 = i17 + 1;
                                                if (!jVar2.request(i18) || ((m02 = gVar.m0(i17)) != str.charAt(i17) && m02 != str2.charAt(i17))) {
                                                    break;
                                                }
                                                i17 = i18;
                                            } else if (!jVar2.request(length + 1) || !K0(gVar.m0(length))) {
                                                gVar.skip(length);
                                                this.f13604p = i11;
                                            }
                                        }
                                        i11 = 0;
                                        if (i11 == 0) {
                                        }
                                    } else {
                                        gVar.readByte();
                                        this.f13604p = 1;
                                        return 1;
                                    }
                                } else {
                                    i10 = 1;
                                    if (i14 == 1) {
                                        gVar.readByte();
                                        this.f13604p = 4;
                                        return 4;
                                    }
                                }
                            } else {
                                gVar.readByte();
                                this.f13604p = 3;
                                return 3;
                            }
                        } else {
                            i10 = 1;
                        }
                        if (i14 != i10 && i14 != 2) {
                            G0("Unexpected value");
                            throw null;
                        }
                        H0();
                        throw null;
                    }
                    H0();
                    throw null;
                }
                gVar.readByte();
                this.f13604p = 9;
                return 9;
            }
        } else {
            iArr[i13 - 1] = 4;
            if (i14 == 5) {
                int M04 = M0(true);
                gVar.readByte();
                if (M04 != 44) {
                    if (M04 != 59) {
                        if (M04 == 125) {
                            this.f13604p = 2;
                            return 2;
                        }
                        G0("Unterminated object");
                        throw null;
                    }
                    H0();
                    throw null;
                }
                z10 = true;
            } else {
                z10 = true;
            }
            int M05 = M0(z10);
            if (M05 != 34) {
                if (M05 != 39) {
                    if (M05 == 125) {
                        if (i14 != 5) {
                            gVar.readByte();
                            this.f13604p = 2;
                            return 2;
                        }
                        G0("Expected name");
                        throw null;
                    }
                    H0();
                    throw null;
                }
                gVar.readByte();
                H0();
                throw null;
            }
            gVar.readByte();
            this.f13604p = 13;
            return 13;
        }
        M0 = M0(true);
        if (M0 == 34) {
        }
    }

    public final int J0(String str, c.a aVar) {
        int length = aVar.f13598a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f13598a[i10])) {
                this.f13604p = 0;
                this.f13596c[this.f13594a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    public final boolean K0(int i10) {
        if (i10 != 9 && i10 != 10 && i10 != 12 && i10 != 13 && i10 != 32) {
            if (i10 != 35) {
                if (i10 != 44) {
                    if (i10 != 47 && i10 != 61) {
                        if (i10 != 123 && i10 != 125 && i10 != 58) {
                            if (i10 != 59) {
                                switch (i10) {
                                    case 91:
                                    case 93:
                                        return false;
                                    case 92:
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            H0();
            throw null;
        }
        return false;
    }

    public final String L0() {
        String str;
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 14) {
            str = O0();
        } else if (i10 == 13) {
            str = N0(u);
        } else if (i10 == 12) {
            str = N0(f13600t);
        } else if (i10 == 15) {
            str = this.f13607s;
        } else {
            throw new a("Expected a name but was " + s0() + " at path " + d0());
        }
        this.f13604p = 0;
        this.f13596c[this.f13594a - 1] = str;
        return str;
    }

    @Override // f6.c
    public final void M() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 2) {
            int i11 = this.f13594a - 1;
            this.f13594a = i11;
            this.f13596c[i11] = null;
            int[] iArr = this.f13597d;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f13604p = 0;
            return;
        }
        throw new a("Expected END_OBJECT but was " + s0() + " at path " + d0());
    }

    public final int M0(boolean z10) {
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            j jVar = this.f13602f;
            if (jVar.request(i11)) {
                long j10 = i10;
                g gVar = this.f13603i;
                byte m02 = gVar.m0(j10);
                if (m02 != 10 && m02 != 32 && m02 != 13 && m02 != 9) {
                    gVar.skip(i11 - 1);
                    if (m02 == 47) {
                        if (!jVar.request(2L)) {
                            return m02;
                        }
                        H0();
                        throw null;
                    }
                    if (m02 != 35) {
                        return m02;
                    }
                    H0();
                    throw null;
                }
                i10 = i11;
            } else {
                if (!z10) {
                    return -1;
                }
                throw new EOFException("End of input");
            }
        }
    }

    public final String N0(k kVar) {
        StringBuilder sb2 = null;
        while (true) {
            long P = this.f13602f.P(kVar);
            if (P != -1) {
                g gVar = this.f13603i;
                if (gVar.m0(P) == 92) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder();
                    }
                    sb2.append(gVar.H0(P));
                    gVar.readByte();
                    sb2.append(P0());
                } else {
                    if (sb2 == null) {
                        String H0 = gVar.H0(P);
                        gVar.readByte();
                        return H0;
                    }
                    sb2.append(gVar.H0(P));
                    gVar.readByte();
                    return sb2.toString();
                }
            } else {
                G0("Unterminated string");
                throw null;
            }
        }
    }

    public final String O0() {
        long P = this.f13602f.P(f13601v);
        g gVar = this.f13603i;
        if (P != -1) {
            return gVar.H0(P);
        }
        return gVar.G0();
    }

    public final char P0() {
        int i10;
        int i11;
        j jVar = this.f13602f;
        if (jVar.request(1L)) {
            g gVar = this.f13603i;
            byte readByte = gVar.readByte();
            if (readByte != 10 && readByte != 34 && readByte != 39 && readByte != 47 && readByte != 92) {
                if (readByte != 98) {
                    if (readByte != 102) {
                        if (readByte == 110) {
                            return '\n';
                        }
                        if (readByte != 114) {
                            if (readByte != 116) {
                                if (readByte == 117) {
                                    if (jVar.request(4L)) {
                                        char c10 = 0;
                                        for (int i12 = 0; i12 < 4; i12++) {
                                            byte m02 = gVar.m0(i12);
                                            char c11 = (char) (c10 << 4);
                                            if (m02 >= 48 && m02 <= 57) {
                                                i11 = m02 - 48;
                                            } else {
                                                if (m02 >= 97 && m02 <= 102) {
                                                    i10 = m02 - 97;
                                                } else {
                                                    if (m02 < 65 || m02 > 70) {
                                                        G0("\\u".concat(gVar.H0(4L)));
                                                        throw null;
                                                    }
                                                    i10 = m02 - 65;
                                                }
                                                i11 = i10 + 10;
                                            }
                                            c10 = (char) (i11 + c11);
                                        }
                                        gVar.skip(4L);
                                        return c10;
                                    }
                                    throw new EOFException("Unterminated escape sequence at path " + d0());
                                }
                                G0("Invalid escape sequence: \\" + ((char) readByte));
                                throw null;
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
            return (char) readByte;
        }
        G0("Unterminated escape sequence");
        throw null;
    }

    public final void Q0(k kVar) {
        while (true) {
            long P = this.f13602f.P(kVar);
            if (P != -1) {
                g gVar = this.f13603i;
                if (gVar.m0(P) == 92) {
                    gVar.skip(P + 1);
                    P0();
                } else {
                    gVar.skip(P + 1);
                    return;
                }
            } else {
                G0("Unterminated string");
                throw null;
            }
        }
    }

    @Override // f6.c
    public final void a() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 3) {
            t0(1);
            this.f13597d[this.f13594a - 1] = 0;
            this.f13604p = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + s0() + " at path " + d0());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f13604p = 0;
        this.f13595b[0] = 8;
        this.f13594a = 1;
        this.f13603i.M();
        this.f13602f.close();
    }

    @Override // f6.c
    public final boolean e0() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 != 2 && i10 != 4 && i10 != 18) {
            return true;
        }
        return false;
    }

    @Override // f6.c
    public final void h() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 1) {
            t0(3);
            this.f13604p = 0;
        } else {
            throw new a("Expected BEGIN_OBJECT but was " + s0() + " at path " + d0());
        }
    }

    @Override // f6.c
    public final boolean h0() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 5) {
            this.f13604p = 0;
            int[] iArr = this.f13597d;
            int i11 = this.f13594a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (i10 == 6) {
            this.f13604p = 0;
            int[] iArr2 = this.f13597d;
            int i12 = this.f13594a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + s0() + " at path " + d0());
    }

    @Override // f6.c
    public final double i0() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 16) {
            this.f13604p = 0;
            int[] iArr = this.f13597d;
            int i11 = this.f13594a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f13605q;
        }
        if (i10 == 17) {
            this.f13607s = this.f13603i.H0(this.f13606r);
        } else if (i10 == 9) {
            this.f13607s = N0(u);
        } else if (i10 == 8) {
            this.f13607s = N0(f13600t);
        } else if (i10 == 10) {
            this.f13607s = O0();
        } else if (i10 != 11) {
            throw new a("Expected a double but was " + s0() + " at path " + d0());
        }
        this.f13604p = 11;
        try {
            double parseDouble = Double.parseDouble(this.f13607s);
            if (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble)) {
                this.f13607s = null;
                this.f13604p = 0;
                int[] iArr2 = this.f13597d;
                int i12 = this.f13594a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseDouble;
            }
            throw new b("JSON forbids NaN and infinities: " + parseDouble + " at path " + d0());
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f13607s + " at path " + d0());
        }
    }

    @Override // f6.c
    public final int m0() {
        String N0;
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 16) {
            long j10 = this.f13605q;
            int i11 = (int) j10;
            if (j10 == i11) {
                this.f13604p = 0;
                int[] iArr = this.f13597d;
                int i12 = this.f13594a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new a("Expected an int but was " + this.f13605q + " at path " + d0());
        }
        if (i10 == 17) {
            this.f13607s = this.f13603i.H0(this.f13606r);
        } else if (i10 != 9 && i10 != 8) {
            if (i10 != 11) {
                throw new a("Expected an int but was " + s0() + " at path " + d0());
            }
        } else {
            if (i10 == 9) {
                N0 = N0(u);
            } else {
                N0 = N0(f13600t);
            }
            this.f13607s = N0;
            try {
                int parseInt = Integer.parseInt(N0);
                this.f13604p = 0;
                int[] iArr2 = this.f13597d;
                int i13 = this.f13594a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f13604p = 11;
        try {
            double parseDouble = Double.parseDouble(this.f13607s);
            int i14 = (int) parseDouble;
            if (i14 == parseDouble) {
                this.f13607s = null;
                this.f13604p = 0;
                int[] iArr3 = this.f13597d;
                int i15 = this.f13594a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new a("Expected an int but was " + this.f13607s + " at path " + d0());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f13607s + " at path " + d0());
        }
    }

    @Override // f6.c
    public final String n0() {
        String H0;
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 10) {
            H0 = O0();
        } else if (i10 == 9) {
            H0 = N0(u);
        } else if (i10 == 8) {
            H0 = N0(f13600t);
        } else if (i10 == 11) {
            H0 = this.f13607s;
            this.f13607s = null;
        } else if (i10 == 16) {
            H0 = Long.toString(this.f13605q);
        } else if (i10 == 17) {
            H0 = this.f13603i.H0(this.f13606r);
        } else {
            throw new a("Expected a string but was " + s0() + " at path " + d0());
        }
        this.f13604p = 0;
        int[] iArr = this.f13597d;
        int i11 = this.f13594a - 1;
        iArr[i11] = iArr[i11] + 1;
        return H0;
    }

    @Override // f6.c
    public final c.b s0() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        switch (i10) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case 4:
                return c.b.END_ARRAY;
            case 5:
            case 6:
                return c.b.BOOLEAN;
            case 7:
                return c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return c.b.NAME;
            case 16:
            case 17:
                return c.b.NUMBER;
            case 18:
                return c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final String toString() {
        return "JsonReader(" + this.f13602f + ")";
    }

    @Override // f6.c
    public final int u0(c.a aVar) {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 < 12 || i10 > 15) {
            return -1;
        }
        if (i10 == 15) {
            return J0(this.f13607s, aVar);
        }
        int j02 = this.f13602f.j0(aVar.f13599b);
        if (j02 != -1) {
            this.f13604p = 0;
            this.f13596c[this.f13594a - 1] = aVar.f13598a[j02];
            return j02;
        }
        String str = this.f13596c[this.f13594a - 1];
        String L0 = L0();
        int J0 = J0(L0, aVar);
        if (J0 == -1) {
            this.f13604p = 15;
            this.f13607s = L0;
            this.f13596c[this.f13594a - 1] = str;
        }
        return J0;
    }

    @Override // f6.c
    public final void y0() {
        int i10 = this.f13604p;
        if (i10 == 0) {
            i10 = I0();
        }
        if (i10 == 14) {
            long P = this.f13602f.P(f13601v);
            g gVar = this.f13603i;
            if (P == -1) {
                P = gVar.f23741b;
            }
            gVar.skip(P);
        } else if (i10 == 13) {
            Q0(u);
        } else if (i10 == 12) {
            Q0(f13600t);
        } else if (i10 != 15) {
            throw new a("Expected a name but was " + s0() + " at path " + d0());
        }
        this.f13604p = 0;
        this.f13596c[this.f13594a - 1] = "null";
    }
}
