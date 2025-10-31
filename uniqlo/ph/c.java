package ph;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* compiled from: JsonWriter.java */
/* loaded from: classes2.dex */
public class c implements Closeable, Flushable {

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f27507r = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f27508s = new String[128];

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f27509t;

    /* renamed from: a, reason: collision with root package name */
    public final Writer f27510a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f27511b;

    /* renamed from: c, reason: collision with root package name */
    public int f27512c;

    /* renamed from: d, reason: collision with root package name */
    public String f27513d;

    /* renamed from: e, reason: collision with root package name */
    public String f27514e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f27515f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f27516i;

    /* renamed from: p, reason: collision with root package name */
    public String f27517p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f27518q;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f27508s[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f27508s;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f27509t = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        int[] iArr = new int[32];
        this.f27511b = iArr;
        this.f27512c = 0;
        if (iArr.length == 0) {
            this.f27511b = Arrays.copyOf(iArr, 0 * 2);
        }
        int[] iArr2 = this.f27511b;
        int i10 = this.f27512c;
        this.f27512c = i10 + 1;
        iArr2[i10] = 6;
        this.f27514e = ":";
        this.f27518q = true;
        Objects.requireNonNull(writer, "out == null");
        this.f27510a = writer;
    }

    public void B0(Number number) {
        boolean z10;
        if (number == null) {
            m0();
            return;
        }
        I0();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 && !f27507r.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f27515f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        a();
        this.f27510a.append((CharSequence) obj);
    }

    public void C() {
        I0();
        a();
        int i10 = this.f27512c;
        int[] iArr = this.f27511b;
        if (i10 == iArr.length) {
            this.f27511b = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = this.f27511b;
        int i11 = this.f27512c;
        this.f27512c = i11 + 1;
        iArr2[i11] = 3;
        this.f27510a.write(123);
    }

    public void G0(String str) {
        if (str == null) {
            m0();
            return;
        }
        I0();
        a();
        s0(str);
    }

    public void H0(boolean z10) {
        String str;
        I0();
        a();
        if (z10) {
            str = "true";
        } else {
            str = "false";
        }
        this.f27510a.write(str);
    }

    public final void I0() {
        if (this.f27517p != null) {
            int n02 = n0();
            if (n02 == 5) {
                this.f27510a.write(44);
            } else if (n02 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            i0();
            this.f27511b[this.f27512c - 1] = 4;
            s0(this.f27517p);
            this.f27517p = null;
        }
    }

    public final void M(int i10, int i11, char c10) {
        int n02 = n0();
        if (n02 != i11 && n02 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f27517p == null) {
            this.f27512c--;
            if (n02 == i11) {
                i0();
            }
            this.f27510a.write(c10);
            return;
        }
        throw new IllegalStateException("Dangling name: " + this.f27517p);
    }

    public final void a() {
        int n02 = n0();
        if (n02 != 1) {
            Writer writer = this.f27510a;
            if (n02 != 2) {
                if (n02 != 4) {
                    if (n02 != 6) {
                        if (n02 == 7) {
                            if (!this.f27515f) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    this.f27511b[this.f27512c - 1] = 7;
                    return;
                }
                writer.append((CharSequence) this.f27514e);
                this.f27511b[this.f27512c - 1] = 5;
                return;
            }
            writer.append(',');
            i0();
            return;
        }
        this.f27511b[this.f27512c - 1] = 2;
        i0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27510a.close();
        int i10 = this.f27512c;
        if (i10 <= 1 && (i10 != 1 || this.f27511b[i10 - 1] == 7)) {
            this.f27512c = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public void d0() {
        M(1, 2, ']');
    }

    public void e0() {
        M(3, 5, '}');
    }

    public void flush() {
        if (this.f27512c != 0) {
            this.f27510a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public void h() {
        I0();
        a();
        int i10 = this.f27512c;
        int[] iArr = this.f27511b;
        if (i10 == iArr.length) {
            this.f27511b = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = this.f27511b;
        int i11 = this.f27512c;
        this.f27512c = i11 + 1;
        iArr2[i11] = 1;
        this.f27510a.write(91);
    }

    public void h0(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f27517p == null) {
            if (this.f27512c != 0) {
                this.f27517p = str;
                return;
            }
            throw new IllegalStateException("JsonWriter is closed.");
        }
        throw new IllegalStateException();
    }

    public final void i0() {
        if (this.f27513d == null) {
            return;
        }
        Writer writer = this.f27510a;
        writer.write(10);
        int i10 = this.f27512c;
        for (int i11 = 1; i11 < i10; i11++) {
            writer.write(this.f27513d);
        }
    }

    public c m0() {
        if (this.f27517p != null) {
            if (this.f27518q) {
                I0();
            } else {
                this.f27517p = null;
                return this;
            }
        }
        a();
        this.f27510a.write("null");
        return this;
    }

    public final int n0() {
        int i10 = this.f27512c;
        if (i10 != 0) {
            return this.f27511b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(String str) {
        String[] strArr;
        String str2;
        if (this.f27516i) {
            strArr = f27509t;
        } else {
            strArr = f27508s;
        }
        Writer writer = this.f27510a;
        writer.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
                if (i10 < i11) {
                    writer.write(str, i10, i11 - i10);
                }
                writer.write(str2);
                i10 = i11 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                }
                writer.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            writer.write(str, i10, length - i10);
        }
        writer.write(34);
    }

    public void t0(double d5) {
        I0();
        if (!this.f27515f && (Double.isNaN(d5) || Double.isInfinite(d5))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d5);
        }
        a();
        this.f27510a.append((CharSequence) Double.toString(d5));
    }

    public void u0(long j10) {
        I0();
        a();
        this.f27510a.write(Long.toString(j10));
    }

    public void y0(Boolean bool) {
        String str;
        if (bool == null) {
            m0();
            return;
        }
        I0();
        a();
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = "false";
        }
        this.f27510a.write(str);
    }
}
