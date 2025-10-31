package ph;

import androidx.datastore.preferences.protobuf.f;
import com.google.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import jh.p;

/* compiled from: JsonReader.java */
/* loaded from: classes2.dex */
public class a implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Reader f27493a;

    /* renamed from: q, reason: collision with root package name */
    public long f27501q;

    /* renamed from: r, reason: collision with root package name */
    public int f27502r;

    /* renamed from: s, reason: collision with root package name */
    public String f27503s;

    /* renamed from: t, reason: collision with root package name */
    public int[] f27504t;

    /* renamed from: v, reason: collision with root package name */
    public String[] f27505v;

    /* renamed from: w, reason: collision with root package name */
    public int[] f27506w;

    /* renamed from: b, reason: collision with root package name */
    public boolean f27494b = false;

    /* renamed from: c, reason: collision with root package name */
    public final char[] f27495c = new char[1024];

    /* renamed from: d, reason: collision with root package name */
    public int f27496d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f27497e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f27498f = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f27499i = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f27500p = 0;
    public int u = 0 + 1;

    /* compiled from: JsonReader.java */
    /* renamed from: ph.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0372a extends f {
        public final void e0(a aVar) {
            if (aVar instanceof com.google.gson.internal.bind.a) {
                com.google.gson.internal.bind.a aVar2 = (com.google.gson.internal.bind.a) aVar;
                aVar2.getClass();
                aVar2.W0(b.NAME);
                Map.Entry entry = (Map.Entry) ((Iterator) aVar2.Y0()).next();
                aVar2.a1(entry.getValue());
                aVar2.a1(new p((String) entry.getKey()));
                return;
            }
            int i10 = aVar.f27500p;
            if (i10 == 0) {
                i10 = aVar.M();
            }
            if (i10 == 13) {
                aVar.f27500p = 9;
                return;
            }
            if (i10 == 12) {
                aVar.f27500p = 8;
            } else {
                if (i10 == 14) {
                    aVar.f27500p = 10;
                    return;
                }
                throw new IllegalStateException("Expected a name but was " + aVar.O0() + aVar.u0());
            }
        }
    }

    static {
        f.f3102a = new C0372a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f27504t = iArr;
        iArr[0] = 6;
        this.f27505v = new String[32];
        this.f27506w = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f27493a = reader;
    }

    public double B0() {
        char c10;
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 15) {
            this.f27500p = 0;
            int[] iArr = this.f27506w;
            int i11 = this.u - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f27501q;
        }
        if (i10 == 16) {
            this.f27503s = new String(this.f27495c, this.f27496d, this.f27502r);
            this.f27496d += this.f27502r;
        } else if (i10 != 8 && i10 != 9) {
            if (i10 == 10) {
                this.f27503s = N0();
            } else if (i10 != 11) {
                throw new IllegalStateException("Expected a double but was " + O0() + u0());
            }
        } else {
            if (i10 == 8) {
                c10 = '\'';
            } else {
                c10 = '\"';
            }
            this.f27503s = L0(c10);
        }
        this.f27500p = 11;
        double parseDouble = Double.parseDouble(this.f27503s);
        if (!this.f27494b && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble + u0());
        }
        this.f27503s = null;
        this.f27500p = 0;
        int[] iArr2 = this.f27506w;
        int i12 = this.u - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return parseDouble;
    }

    public final void C() {
        if (this.f27494b) {
            return;
        }
        V0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public int G0() {
        char c10;
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 15) {
            long j10 = this.f27501q;
            int i11 = (int) j10;
            if (j10 == i11) {
                this.f27500p = 0;
                int[] iArr = this.f27506w;
                int i12 = this.u - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new NumberFormatException("Expected an int but was " + this.f27501q + u0());
        }
        if (i10 == 16) {
            this.f27503s = new String(this.f27495c, this.f27496d, this.f27502r);
            this.f27496d += this.f27502r;
        } else {
            if (i10 != 8 && i10 != 9 && i10 != 10) {
                throw new IllegalStateException("Expected an int but was " + O0() + u0());
            }
            if (i10 == 10) {
                this.f27503s = N0();
            } else {
                if (i10 == 8) {
                    c10 = '\'';
                } else {
                    c10 = '\"';
                }
                this.f27503s = L0(c10);
            }
            try {
                int parseInt = Integer.parseInt(this.f27503s);
                this.f27500p = 0;
                int[] iArr2 = this.f27506w;
                int i13 = this.u - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.f27500p = 11;
        double parseDouble = Double.parseDouble(this.f27503s);
        int i14 = (int) parseDouble;
        if (i14 == parseDouble) {
            this.f27503s = null;
            this.f27500p = 0;
            int[] iArr3 = this.f27506w;
            int i15 = this.u - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        }
        throw new NumberFormatException("Expected an int but was " + this.f27503s + u0());
    }

    public long H0() {
        char c10;
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 15) {
            this.f27500p = 0;
            int[] iArr = this.f27506w;
            int i11 = this.u - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f27501q;
        }
        if (i10 == 16) {
            this.f27503s = new String(this.f27495c, this.f27496d, this.f27502r);
            this.f27496d += this.f27502r;
        } else {
            if (i10 != 8 && i10 != 9 && i10 != 10) {
                throw new IllegalStateException("Expected a long but was " + O0() + u0());
            }
            if (i10 == 10) {
                this.f27503s = N0();
            } else {
                if (i10 == 8) {
                    c10 = '\'';
                } else {
                    c10 = '\"';
                }
                this.f27503s = L0(c10);
            }
            try {
                long parseLong = Long.parseLong(this.f27503s);
                this.f27500p = 0;
                int[] iArr2 = this.f27506w;
                int i12 = this.u - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        this.f27500p = 11;
        double parseDouble = Double.parseDouble(this.f27503s);
        long j10 = (long) parseDouble;
        if (j10 == parseDouble) {
            this.f27503s = null;
            this.f27500p = 0;
            int[] iArr3 = this.f27506w;
            int i13 = this.u - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return j10;
        }
        throw new NumberFormatException("Expected a long but was " + this.f27503s + u0());
    }

    public String I0() {
        String L0;
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 14) {
            L0 = N0();
        } else if (i10 == 12) {
            L0 = L0('\'');
        } else if (i10 == 13) {
            L0 = L0('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + O0() + u0());
        }
        this.f27500p = 0;
        this.f27505v[this.u - 1] = L0;
        return L0;
    }

    public final int J0(boolean z10) {
        int i10 = this.f27496d;
        int i11 = this.f27497e;
        while (true) {
            boolean z11 = true;
            if (i10 == i11) {
                this.f27496d = i10;
                if (!h0(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + u0());
                }
                i10 = this.f27496d;
                i11 = this.f27497e;
            }
            int i12 = i10 + 1;
            char[] cArr = this.f27495c;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f27498f++;
                this.f27499i = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f27496d = i12;
                    if (i12 == i11) {
                        this.f27496d = i12 - 1;
                        boolean h02 = h0(2);
                        this.f27496d++;
                        if (!h02) {
                            return c10;
                        }
                    }
                    C();
                    int i13 = this.f27496d;
                    char c11 = cArr[i13];
                    if (c11 != '*') {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f27496d = i13 + 1;
                        S0();
                        i10 = this.f27496d;
                        i11 = this.f27497e;
                    } else {
                        this.f27496d = i13 + 1;
                        while (true) {
                            if (this.f27496d + 2 > this.f27497e && !h0(2)) {
                                z11 = false;
                                break;
                            }
                            int i14 = this.f27496d;
                            if (cArr[i14] == '\n') {
                                this.f27498f++;
                                this.f27499i = i14 + 1;
                            } else {
                                for (int i15 = 0; i15 < 2; i15++) {
                                    if (cArr[this.f27496d + i15] != "*/".charAt(i15)) {
                                        break;
                                    }
                                }
                                break;
                            }
                            this.f27496d++;
                        }
                        if (z11) {
                            i10 = this.f27496d + 2;
                            i11 = this.f27497e;
                        } else {
                            V0("Unterminated comment");
                            throw null;
                        }
                    }
                } else if (c10 == '#') {
                    this.f27496d = i12;
                    C();
                    S0();
                    i10 = this.f27496d;
                    i11 = this.f27497e;
                } else {
                    this.f27496d = i12;
                    return c10;
                }
            }
            i10 = i12;
        }
    }

    public void K0() {
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 7) {
            this.f27500p = 0;
            int[] iArr = this.f27506w;
            int i11 = this.u - 1;
            iArr[i11] = iArr[i11] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + O0() + u0());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        r10.f27496d = r8;
        r8 = (r8 - r2) - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r8 + 1) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r4 - r2) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
    
        r1.append(r7, r2, r4 - r2);
        r10.f27496d = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String L0(char c10) {
        char[] cArr;
        int i10;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f27496d;
            int i12 = this.f27497e;
            while (true) {
                int i13 = i11;
                while (true) {
                    cArr = this.f27495c;
                    if (i13 >= i12) {
                        break;
                    }
                    int i14 = i13 + 1;
                    char c11 = cArr[i13];
                    if (c11 == c10) {
                        this.f27496d = i14;
                        int i15 = (i14 - i11) - 1;
                        if (sb2 == null) {
                            return new String(cArr, i11, i15);
                        }
                        sb2.append(cArr, i11, i15);
                        return sb2.toString();
                    }
                    if (c11 == '\\') {
                        break;
                    }
                    if (c11 == '\n') {
                        this.f27498f++;
                        this.f27499i = i14;
                    }
                    i13 = i14;
                }
                sb2.append(cArr, i11, i10);
                sb2.append(Q0());
                i11 = this.f27496d;
                i12 = this.f27497e;
            }
        } while (h0(1));
        V0("Unterminated string");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0208, code lost:
    
        if (t0(r1) != false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x020a, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x020b, code lost:
    
        if (r5 != 2) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x020d, code lost:
    
        if (r13 == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0213, code lost:
    
        if (r7 != Long.MIN_VALUE) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0215, code lost:
    
        if (r12 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x021b, code lost:
    
        if (r7 != 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x021d, code lost:
    
        if (r12 != 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x021f, code lost:
    
        if (r12 == 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0222, code lost:
    
        r7 = -r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0223, code lost:
    
        r19.f27501q = r7;
        r19.f27496d += r11;
        r7 = 15;
        r19.f27500p = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x022f, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0230, code lost:
    
        if (r5 == r1) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0233, code lost:
    
        if (r5 == 4) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0236, code lost:
    
        if (r5 != 7) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0238, code lost:
    
        r19.f27502r = r11;
        r7 = 16;
        r19.f27500p = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0272 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int M() {
        int J0;
        int i10;
        int J02;
        String str;
        String str2;
        int i11;
        char c10;
        long j10;
        int i12;
        int i13;
        boolean z10;
        int i14;
        int[] iArr = this.f27504t;
        int i15 = this.u;
        int i16 = iArr[i15 - 1];
        char[] cArr = this.f27495c;
        if (i16 == 1) {
            iArr[i15 - 1] = 2;
        } else if (i16 == 2) {
            int J03 = J0(true);
            if (J03 != 44) {
                if (J03 != 59) {
                    if (J03 == 93) {
                        this.f27500p = 4;
                        return 4;
                    }
                    V0("Unterminated array");
                    throw null;
                }
                C();
            }
        } else if (i16 != 3 && i16 != 5) {
            if (i16 == 4) {
                iArr[i15 - 1] = 5;
                int J04 = J0(true);
                if (J04 != 58) {
                    if (J04 == 61) {
                        C();
                        if (this.f27496d < this.f27497e || h0(1)) {
                            int i17 = this.f27496d;
                            if (cArr[i17] == '>') {
                                this.f27496d = i17 + 1;
                            }
                        }
                    } else {
                        V0("Expected ':'");
                        throw null;
                    }
                }
            } else {
                if (i16 == 6) {
                    if (this.f27494b) {
                        J0(true);
                        int i18 = this.f27496d - 1;
                        this.f27496d = i18;
                        if (i18 + 5 <= this.f27497e || h0(5)) {
                            int i19 = this.f27496d;
                            if (cArr[i19] == ')' && cArr[i19 + 1] == ']' && cArr[i19 + 2] == '}' && cArr[i19 + 3] == '\'' && cArr[i19 + 4] == '\n') {
                                this.f27496d = i19 + 5;
                            }
                        }
                    }
                    this.f27504t[this.u - 1] = 7;
                    i10 = 0;
                    J02 = J0(true);
                    if (J02 != 34) {
                        if (J02 != 39) {
                            if (J02 != 44 && J02 != 59) {
                                if (J02 != 91) {
                                    if (J02 != 93) {
                                        if (J02 != 123) {
                                            int i20 = this.f27496d - 1;
                                            this.f27496d = i20;
                                            char c11 = cArr[i20];
                                            if (c11 != 't' && c11 != 'T') {
                                                if (c11 != 'f' && c11 != 'F') {
                                                    if (c11 == 'n' || c11 == 'N') {
                                                        str = "null";
                                                        str2 = "NULL";
                                                        i11 = 7;
                                                    }
                                                    i11 = i10;
                                                    if (i11 == 0) {
                                                        return i11;
                                                    }
                                                    int i21 = this.f27496d;
                                                    int i22 = this.f27497e;
                                                    long j11 = 0;
                                                    int i23 = i10;
                                                    int i24 = i23;
                                                    int i25 = i24;
                                                    boolean z11 = true;
                                                    long j12 = 0;
                                                    while (true) {
                                                        if (i21 + i24 == i22) {
                                                            if (i24 == cArr.length) {
                                                                break;
                                                            }
                                                            if (!h0(i24 + 1)) {
                                                                break;
                                                            }
                                                            int i26 = this.f27496d;
                                                            i22 = this.f27497e;
                                                            i21 = i26;
                                                        }
                                                        char c12 = cArr[i21 + i24];
                                                        if (c12 != '+') {
                                                            if (c12 != 'E' && c12 != 'e') {
                                                                if (c12 != '-') {
                                                                    if (c12 != '.') {
                                                                        if (c12 < '0' || c12 > '9') {
                                                                            break;
                                                                        }
                                                                        if (i23 != 1 && i23 != 0) {
                                                                            if (i23 == 2) {
                                                                                if (j12 == j11) {
                                                                                    break;
                                                                                }
                                                                                long j13 = (10 * j12) - (c12 - '0');
                                                                                if (j12 <= -922337203685477580L && (j12 != -922337203685477580L || j13 >= j12)) {
                                                                                    z10 = false;
                                                                                } else {
                                                                                    z10 = true;
                                                                                }
                                                                                z11 &= z10;
                                                                                j12 = j13;
                                                                            } else if (i23 == 3) {
                                                                                i23 = 4;
                                                                            } else {
                                                                                i12 = 6;
                                                                                if (i23 == 5 || i23 == 6) {
                                                                                    i23 = 7;
                                                                                }
                                                                            }
                                                                            i12 = 6;
                                                                        } else {
                                                                            i12 = 6;
                                                                            j12 = -(c12 - '0');
                                                                            i23 = 2;
                                                                        }
                                                                        j10 = 0;
                                                                    } else {
                                                                        j10 = j11;
                                                                        i12 = 6;
                                                                        if (i23 != 2) {
                                                                            break;
                                                                        }
                                                                        i13 = 3;
                                                                        i23 = i13;
                                                                    }
                                                                } else {
                                                                    j10 = j11;
                                                                    i12 = 6;
                                                                    if (i23 == 0) {
                                                                        i23 = 1;
                                                                        i25 = 1;
                                                                    } else {
                                                                        if (i23 != 5) {
                                                                            break;
                                                                        }
                                                                        i13 = i12;
                                                                        i23 = i13;
                                                                    }
                                                                }
                                                            } else {
                                                                j10 = j11;
                                                                i12 = 6;
                                                                if (i23 != 2 && i23 != 4) {
                                                                    break;
                                                                }
                                                                i23 = 5;
                                                            }
                                                            if (i14 == 0) {
                                                                return i14;
                                                            }
                                                            if (t0(cArr[this.f27496d])) {
                                                                C();
                                                                this.f27500p = 10;
                                                                return 10;
                                                            }
                                                            V0("Expected value");
                                                            throw null;
                                                        }
                                                        j10 = j11;
                                                        i12 = 6;
                                                        if (i23 != 5) {
                                                            break;
                                                        }
                                                        i13 = i12;
                                                        i23 = i13;
                                                        i24++;
                                                        j11 = j10;
                                                    }
                                                    i14 = 0;
                                                    if (i14 == 0) {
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
                                            int i27 = 1;
                                            while (true) {
                                                if (i27 < length) {
                                                    if ((this.f27496d + i27 >= this.f27497e && !h0(i27 + 1)) || ((c10 = cArr[this.f27496d + i27]) != str.charAt(i27) && c10 != str2.charAt(i27))) {
                                                        break;
                                                    }
                                                    i27++;
                                                } else if ((this.f27496d + length >= this.f27497e && !h0(length + 1)) || !t0(cArr[this.f27496d + length])) {
                                                    this.f27496d += length;
                                                    this.f27500p = i11;
                                                }
                                            }
                                            i11 = i10;
                                            if (i11 == 0) {
                                            }
                                        } else {
                                            this.f27500p = 1;
                                            return 1;
                                        }
                                    } else if (i16 == 1) {
                                        this.f27500p = 4;
                                        return 4;
                                    }
                                } else {
                                    this.f27500p = 3;
                                    return 3;
                                }
                            }
                            if (i16 != 1 && i16 != 2) {
                                V0("Unexpected value");
                                throw null;
                            }
                            C();
                            this.f27496d--;
                            this.f27500p = 7;
                            return 7;
                        }
                        C();
                        this.f27500p = 8;
                        return 8;
                    }
                    this.f27500p = 9;
                    return 9;
                }
                if (i16 == 7) {
                    i10 = 0;
                    if (J0(false) == -1) {
                        this.f27500p = 17;
                        return 17;
                    }
                    C();
                    this.f27496d--;
                } else {
                    i10 = 0;
                    if (i16 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                J02 = J0(true);
                if (J02 != 34) {
                }
            }
        } else {
            iArr[i15 - 1] = 4;
            if (i16 == 5 && (J0 = J0(true)) != 44) {
                if (J0 != 59) {
                    if (J0 == 125) {
                        this.f27500p = 2;
                        return 2;
                    }
                    V0("Unterminated object");
                    throw null;
                }
                C();
            }
            int J05 = J0(true);
            if (J05 != 34) {
                if (J05 != 39) {
                    if (J05 != 125) {
                        C();
                        this.f27496d--;
                        if (t0((char) J05)) {
                            this.f27500p = 14;
                            return 14;
                        }
                        V0("Expected name");
                        throw null;
                    }
                    if (i16 != 5) {
                        this.f27500p = 2;
                        return 2;
                    }
                    V0("Expected name");
                    throw null;
                }
                C();
                this.f27500p = 12;
                return 12;
            }
            this.f27500p = 13;
            return 13;
        }
        i10 = 0;
        J02 = J0(true);
        if (J02 != 34) {
        }
    }

    public String M0() {
        String str;
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 10) {
            str = N0();
        } else if (i10 == 8) {
            str = L0('\'');
        } else if (i10 == 9) {
            str = L0('\"');
        } else if (i10 == 11) {
            str = this.f27503s;
            this.f27503s = null;
        } else if (i10 == 15) {
            str = Long.toString(this.f27501q);
        } else if (i10 == 16) {
            str = new String(this.f27495c, this.f27496d, this.f27502r);
            this.f27496d += this.f27502r;
        } else {
            throw new IllegalStateException("Expected a string but was " + O0() + u0());
        }
        this.f27500p = 0;
        int[] iArr = this.f27506w;
        int i11 = this.u - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        C();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String N0() {
        char[] cArr;
        String sb2;
        StringBuilder sb3 = null;
        int i10 = 0;
        do {
            int i11 = 0;
            while (true) {
                int i12 = this.f27496d;
                int i13 = i12 + i11;
                int i14 = this.f27497e;
                cArr = this.f27495c;
                if (i13 < i14) {
                    char c10 = cArr[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i11 < cArr.length) {
                    if (h0(i11 + 1)) {
                    }
                } else {
                    if (sb3 == null) {
                        sb3 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb3.append(cArr, this.f27496d, i11);
                    this.f27496d += i11;
                }
            }
            i10 = i11;
            if (sb3 != null) {
                sb2 = new String(cArr, this.f27496d, i10);
            } else {
                sb3.append(cArr, this.f27496d, i10);
                sb2 = sb3.toString();
            }
            this.f27496d += i10;
            return sb2;
        } while (h0(1));
        if (sb3 != null) {
        }
        this.f27496d += i10;
        return sb2;
    }

    public b O0() {
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        switch (i10) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void P0(int i10) {
        int i11 = this.u;
        int[] iArr = this.f27504t;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f27504t = Arrays.copyOf(iArr, i12);
            this.f27506w = Arrays.copyOf(this.f27506w, i12);
            this.f27505v = (String[]) Arrays.copyOf(this.f27505v, i12);
        }
        int[] iArr2 = this.f27504t;
        int i13 = this.u;
        this.u = i13 + 1;
        iArr2[i13] = i10;
    }

    public final char Q0() {
        int i10;
        int i11;
        if (this.f27496d == this.f27497e && !h0(1)) {
            V0("Unterminated escape sequence");
            throw null;
        }
        int i12 = this.f27496d;
        int i13 = i12 + 1;
        this.f27496d = i13;
        char[] cArr = this.f27495c;
        char c10 = cArr[i12];
        if (c10 != '\n') {
            if (c10 != '\"' && c10 != '\'' && c10 != '/' && c10 != '\\') {
                if (c10 != 'b') {
                    if (c10 != 'f') {
                        if (c10 == 'n') {
                            return '\n';
                        }
                        if (c10 != 'r') {
                            if (c10 != 't') {
                                if (c10 == 'u') {
                                    if (i13 + 4 > this.f27497e && !h0(4)) {
                                        V0("Unterminated escape sequence");
                                        throw null;
                                    }
                                    int i14 = this.f27496d;
                                    int i15 = i14 + 4;
                                    char c11 = 0;
                                    while (i14 < i15) {
                                        char c12 = cArr[i14];
                                        char c13 = (char) (c11 << 4);
                                        if (c12 >= '0' && c12 <= '9') {
                                            i11 = c12 - '0';
                                        } else {
                                            if (c12 >= 'a' && c12 <= 'f') {
                                                i10 = c12 - 'a';
                                            } else if (c12 >= 'A' && c12 <= 'F') {
                                                i10 = c12 - 'A';
                                            } else {
                                                throw new NumberFormatException("\\u".concat(new String(cArr, this.f27496d, 4)));
                                            }
                                            i11 = i10 + 10;
                                        }
                                        c11 = (char) (i11 + c13);
                                        i14++;
                                    }
                                    this.f27496d += 4;
                                    return c11;
                                }
                                V0("Invalid escape sequence");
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
        } else {
            this.f27498f++;
            this.f27499i = i13;
        }
        return c10;
    }

    public final void R0(char c10) {
        do {
            int i10 = this.f27496d;
            int i11 = this.f27497e;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = this.f27495c[i10];
                if (c11 == c10) {
                    this.f27496d = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f27496d = i12;
                    Q0();
                    i10 = this.f27496d;
                    i11 = this.f27497e;
                } else {
                    if (c11 == '\n') {
                        this.f27498f++;
                        this.f27499i = i12;
                    }
                    i10 = i12;
                }
            }
            this.f27496d = i10;
        } while (h0(1));
        V0("Unterminated string");
        throw null;
    }

    public final void S0() {
        char c10;
        do {
            if (this.f27496d < this.f27497e || h0(1)) {
                int i10 = this.f27496d;
                int i11 = i10 + 1;
                this.f27496d = i11;
                c10 = this.f27495c[i10];
                if (c10 == '\n') {
                    this.f27498f++;
                    this.f27499i = i11;
                    return;
                }
            } else {
                return;
            }
        } while (c10 != '\r');
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.RegionMaker.calcSwitchOut(RegionMaker.java:923)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:797)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:157)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:242)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    public final void T0() {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f27496d
            int r2 = r1 + r0
            int r3 = r4.f27497e
            if (r2 >= r3) goto L51
            char[] r2 = r4.f27495c
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.C()
        L4b:
            int r1 = r4.f27496d
            int r1 = r1 + r0
            r4.f27496d = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f27496d = r1
            r0 = 1
            boolean r0 = r4.h0(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ph.a.T0():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0011. Please report as an issue. */
    public void U0() {
        int i10 = 0;
        do {
            int i11 = this.f27500p;
            if (i11 == 0) {
                i11 = M();
            }
            switch (i11) {
                case 1:
                    P0(3);
                    i10++;
                    this.f27500p = 0;
                    break;
                case 2:
                    if (i10 == 0) {
                        this.f27505v[this.u - 1] = null;
                    }
                    this.u--;
                    i10--;
                    this.f27500p = 0;
                    break;
                case 3:
                    P0(1);
                    i10++;
                    this.f27500p = 0;
                    break;
                case 4:
                    this.u--;
                    i10--;
                    this.f27500p = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f27500p = 0;
                    break;
                case 8:
                    R0('\'');
                    this.f27500p = 0;
                    break;
                case 9:
                    R0('\"');
                    this.f27500p = 0;
                    break;
                case 10:
                    T0();
                    this.f27500p = 0;
                    break;
                case 12:
                    R0('\'');
                    if (i10 == 0) {
                        this.f27505v[this.u - 1] = "<skipped>";
                    }
                    this.f27500p = 0;
                    break;
                case 13:
                    R0('\"');
                    if (i10 == 0) {
                        this.f27505v[this.u - 1] = "<skipped>";
                    }
                    this.f27500p = 0;
                    break;
                case 14:
                    T0();
                    if (i10 == 0) {
                        this.f27505v[this.u - 1] = "<skipped>";
                    }
                    this.f27500p = 0;
                    break;
                case 16:
                    this.f27496d += this.f27502r;
                    this.f27500p = 0;
                    break;
                case 17:
                    return;
            }
        } while (i10 > 0);
        int[] iArr = this.f27506w;
        int i12 = this.u - 1;
        iArr[i12] = iArr[i12] + 1;
    }

    public final void V0(String str) {
        StringBuilder o10 = a0.a.o(str);
        o10.append(u0());
        throw new MalformedJsonException(o10.toString());
    }

    public void a() {
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 3) {
            P0(1);
            this.f27506w[this.u - 1] = 0;
            this.f27500p = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + O0() + u0());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27500p = 0;
        this.f27504t[0] = 8;
        this.u = 1;
        this.f27493a.close();
    }

    public void d0() {
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 4) {
            int i11 = this.u - 1;
            this.u = i11;
            int[] iArr = this.f27506w;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f27500p = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + O0() + u0());
    }

    public void e0() {
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 2) {
            int i11 = this.u - 1;
            this.u = i11;
            this.f27505v[i11] = null;
            int[] iArr = this.f27506w;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
            this.f27500p = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + O0() + u0());
    }

    public void h() {
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 1) {
            P0(3);
            this.f27500p = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + O0() + u0());
        }
    }

    public final boolean h0(int i10) {
        int i11;
        int i12;
        int i13 = this.f27499i;
        int i14 = this.f27496d;
        this.f27499i = i13 - i14;
        int i15 = this.f27497e;
        char[] cArr = this.f27495c;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f27497e = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f27497e = 0;
        }
        this.f27496d = 0;
        do {
            int i17 = this.f27497e;
            int read = this.f27493a.read(cArr, i17, cArr.length - i17);
            if (read == -1) {
                return false;
            }
            i11 = this.f27497e + read;
            this.f27497e = i11;
            if (this.f27498f == 0 && (i12 = this.f27499i) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f27496d++;
                this.f27499i = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    public String i0() {
        return m0(false);
    }

    public final String m0(boolean z10) {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = 0;
        while (true) {
            int i11 = this.u;
            if (i10 < i11) {
                int i12 = this.f27504t[i10];
                if (i12 != 1 && i12 != 2) {
                    if (i12 == 3 || i12 == 4 || i12 == 5) {
                        sb2.append('.');
                        String str = this.f27505v[i10];
                        if (str != null) {
                            sb2.append(str);
                        }
                    }
                } else {
                    int i13 = this.f27506w[i10];
                    if (z10 && i13 > 0 && i10 == i11 - 1) {
                        i13--;
                    }
                    sb2.append('[');
                    sb2.append(i13);
                    sb2.append(']');
                }
                i10++;
            } else {
                return sb2.toString();
            }
        }
    }

    public String n0() {
        return m0(true);
    }

    public boolean s0() {
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 != 2 && i10 != 4 && i10 != 17) {
            return true;
        }
        return false;
    }

    public final boolean t0(char c10) {
        if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
            if (c10 != '#') {
                if (c10 != ',') {
                    if (c10 != '/' && c10 != '=') {
                        if (c10 != '{' && c10 != '}' && c10 != ':') {
                            if (c10 != ';') {
                                switch (c10) {
                                    case '[':
                                    case ']':
                                        return false;
                                    case '\\':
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
            C();
            return false;
        }
        return false;
    }

    public String toString() {
        return getClass().getSimpleName() + u0();
    }

    public final String u0() {
        StringBuilder j10 = androidx.activity.b.j(" at line ", this.f27498f + 1, " column ", (this.f27496d - this.f27499i) + 1, " path ");
        j10.append(i0());
        return j10.toString();
    }

    public boolean y0() {
        int i10 = this.f27500p;
        if (i10 == 0) {
            i10 = M();
        }
        if (i10 == 5) {
            this.f27500p = 0;
            int[] iArr = this.f27506w;
            int i11 = this.u - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (i10 == 6) {
            this.f27500p = 0;
            int[] iArr2 = this.f27506w;
            int i12 = this.u - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + O0() + u0());
    }
}
