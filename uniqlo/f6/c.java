package f6;

import a2.p;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import mt.g;
import mt.k;
import mt.u;

/* compiled from: JsonReader.java */
/* loaded from: classes.dex */
public abstract class c implements Closeable {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f13593e = new String[128];

    /* renamed from: a, reason: collision with root package name */
    public int f13594a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f13595b = new int[32];

    /* renamed from: c, reason: collision with root package name */
    public String[] f13596c = new String[32];

    /* renamed from: d, reason: collision with root package name */
    public int[] f13597d = new int[32];

    /* compiled from: JsonReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String[] f13598a;

        /* renamed from: b, reason: collision with root package name */
        public final u f13599b;

        public a(String[] strArr, u uVar) {
            this.f13598a = strArr;
            this.f13599b = uVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: IOException -> 0x006b, TryCatch #0 {IOException -> 0x006b, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:13:0x0042, B:15:0x003a, B:16:0x003d, B:27:0x0047, B:29:0x004a, B:32:0x0059), top: B:1:0x0000 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static a a(String... strArr) {
            String str;
            try {
                k[] kVarArr = new k[strArr.length];
                g gVar = new g();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    String str2 = strArr[i10];
                    String[] strArr2 = c.f13593e;
                    gVar.N0(34);
                    int length = str2.length();
                    int i11 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        char charAt = str2.charAt(i12);
                        if (charAt < 128) {
                            str = strArr2[charAt];
                            if (str == null) {
                            }
                            if (i11 < i12) {
                                gVar.T0(i11, i12, str2);
                            }
                            gVar.U0(str);
                            i11 = i12 + 1;
                        } else {
                            if (charAt == 8232) {
                                str = "\\u2028";
                            } else if (charAt == 8233) {
                                str = "\\u2029";
                            }
                            if (i11 < i12) {
                            }
                            gVar.U0(str);
                            i11 = i12 + 1;
                        }
                    }
                    if (i11 < length) {
                        gVar.T0(i11, length, str2);
                    }
                    gVar.N0(34);
                    gVar.readByte();
                    kVarArr[i10] = gVar.a0();
                }
                String[] strArr3 = (String[]) strArr.clone();
                int i13 = u.f23764d;
                return new a(strArr3, u.a.b(kVarArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* compiled from: JsonReader.java */
    /* loaded from: classes.dex */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f13593e[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f13593e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract void B0();

    public abstract void C();

    public final void G0(String str) {
        StringBuilder m4 = p.m(str, " at path ");
        m4.append(d0());
        throw new f6.b(m4.toString());
    }

    public abstract void M();

    public abstract void a();

    public final String d0() {
        int i10 = this.f13594a;
        int[] iArr = this.f13595b;
        String[] strArr = this.f13596c;
        int[] iArr2 = this.f13597d;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i12 != 1 && i12 != 2) {
                if (i12 == 3 || i12 == 4 || i12 == 5) {
                    sb2.append('.');
                    String str = strArr[i11];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
            } else {
                sb2.append('[');
                sb2.append(iArr2[i11]);
                sb2.append(']');
            }
        }
        return sb2.toString();
    }

    public abstract boolean e0();

    public abstract void h();

    public abstract boolean h0();

    public abstract double i0();

    public abstract int m0();

    public abstract String n0();

    public abstract b s0();

    public final void t0(int i10) {
        int i11 = this.f13594a;
        int[] iArr = this.f13595b;
        if (i11 == iArr.length) {
            if (i11 != 256) {
                this.f13595b = Arrays.copyOf(iArr, iArr.length * 2);
                String[] strArr = this.f13596c;
                this.f13596c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                int[] iArr2 = this.f13597d;
                this.f13597d = Arrays.copyOf(iArr2, iArr2.length * 2);
            } else {
                throw new f6.a("Nesting too deep at " + d0());
            }
        }
        int[] iArr3 = this.f13595b;
        int i12 = this.f13594a;
        this.f13594a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int u0(a aVar);

    public abstract void y0();
}
