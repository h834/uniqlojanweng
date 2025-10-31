package com.google.gson.internal.bind;

import com.google.gson.stream.MalformedJsonException;
import java.io.Reader;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import jh.j;
import jh.m;
import jh.n;
import jh.o;
import jh.p;
import lh.l;

/* compiled from: JsonTreeReader.java */
/* loaded from: classes2.dex */
public final class a extends ph.a {
    public static final C0128a B = new C0128a();
    public static final Object C = new Object();
    public int[] A;

    /* renamed from: x, reason: collision with root package name */
    public Object[] f10281x;

    /* renamed from: y, reason: collision with root package name */
    public int f10282y;

    /* renamed from: z, reason: collision with root package name */
    public String[] f10283z;

    /* compiled from: JsonTreeReader.java */
    /* renamed from: com.google.gson.internal.bind.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0128a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    /* compiled from: JsonTreeReader.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10284a;

        static {
            int[] iArr = new int[ph.b.values().length];
            f10284a = iArr;
            try {
                iArr[ph.b.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10284a[ph.b.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10284a[ph.b.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10284a[ph.b.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a(m mVar) {
        super(B);
        this.f10281x = new Object[32];
        this.f10282y = 0;
        this.f10283z = new String[32];
        this.A = new int[32];
        a1(mVar);
    }

    private String m0(boolean z10) {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = 0;
        while (true) {
            int i11 = this.f10282y;
            if (i10 < i11) {
                Object[] objArr = this.f10281x;
                Object obj = objArr[i10];
                if (obj instanceof j) {
                    i10++;
                    if (i10 < i11 && (objArr[i10] instanceof Iterator)) {
                        int i12 = this.A[i10];
                        if (z10 && i12 > 0 && (i10 == i11 - 1 || i10 == i11 - 2)) {
                            i12--;
                        }
                        sb2.append('[');
                        sb2.append(i12);
                        sb2.append(']');
                    }
                } else if ((obj instanceof o) && (i10 = i10 + 1) < i11 && (objArr[i10] instanceof Iterator)) {
                    sb2.append('.');
                    String str = this.f10283z[i10];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
                i10++;
            } else {
                return sb2.toString();
            }
        }
    }

    private String u0() {
        return " at path " + m0(false);
    }

    @Override // ph.a
    public final double B0() {
        double parseDouble;
        ph.b O0 = O0();
        ph.b bVar = ph.b.NUMBER;
        if (O0 != bVar && O0 != ph.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + O0 + u0());
        }
        p pVar = (p) Y0();
        if (pVar.f18058a instanceof Number) {
            parseDouble = pVar.j().doubleValue();
        } else {
            parseDouble = Double.parseDouble(pVar.h());
        }
        if (!this.f27494b && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + parseDouble);
        }
        Z0();
        int i10 = this.f10282y;
        if (i10 > 0) {
            int[] iArr = this.A;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return parseDouble;
    }

    @Override // ph.a
    public final int G0() {
        int parseInt;
        ph.b O0 = O0();
        ph.b bVar = ph.b.NUMBER;
        if (O0 != bVar && O0 != ph.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + O0 + u0());
        }
        p pVar = (p) Y0();
        if (pVar.f18058a instanceof Number) {
            parseInt = pVar.j().intValue();
        } else {
            parseInt = Integer.parseInt(pVar.h());
        }
        Z0();
        int i10 = this.f10282y;
        if (i10 > 0) {
            int[] iArr = this.A;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return parseInt;
    }

    @Override // ph.a
    public final long H0() {
        long parseLong;
        ph.b O0 = O0();
        ph.b bVar = ph.b.NUMBER;
        if (O0 != bVar && O0 != ph.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + O0 + u0());
        }
        p pVar = (p) Y0();
        if (pVar.f18058a instanceof Number) {
            parseLong = pVar.j().longValue();
        } else {
            parseLong = Long.parseLong(pVar.h());
        }
        Z0();
        int i10 = this.f10282y;
        if (i10 > 0) {
            int[] iArr = this.A;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return parseLong;
    }

    @Override // ph.a
    public final String I0() {
        return X0(false);
    }

    @Override // ph.a
    public final void K0() {
        W0(ph.b.NULL);
        Z0();
        int i10 = this.f10282y;
        if (i10 > 0) {
            int[] iArr = this.A;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // ph.a
    public final String M0() {
        ph.b O0 = O0();
        ph.b bVar = ph.b.STRING;
        if (O0 != bVar && O0 != ph.b.NUMBER) {
            throw new IllegalStateException("Expected " + bVar + " but was " + O0 + u0());
        }
        String h = ((p) Z0()).h();
        int i10 = this.f10282y;
        if (i10 > 0) {
            int[] iArr = this.A;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return h;
    }

    @Override // ph.a
    public final ph.b O0() {
        if (this.f10282y == 0) {
            return ph.b.END_DOCUMENT;
        }
        Object Y0 = Y0();
        if (Y0 instanceof Iterator) {
            boolean z10 = this.f10281x[this.f10282y - 2] instanceof o;
            Iterator it = (Iterator) Y0;
            if (it.hasNext()) {
                if (z10) {
                    return ph.b.NAME;
                }
                a1(it.next());
                return O0();
            }
            if (z10) {
                return ph.b.END_OBJECT;
            }
            return ph.b.END_ARRAY;
        }
        if (Y0 instanceof o) {
            return ph.b.BEGIN_OBJECT;
        }
        if (Y0 instanceof j) {
            return ph.b.BEGIN_ARRAY;
        }
        if (Y0 instanceof p) {
            Serializable serializable = ((p) Y0).f18058a;
            if (serializable instanceof String) {
                return ph.b.STRING;
            }
            if (serializable instanceof Boolean) {
                return ph.b.BOOLEAN;
            }
            if (serializable instanceof Number) {
                return ph.b.NUMBER;
            }
            throw new AssertionError();
        }
        if (Y0 instanceof n) {
            return ph.b.NULL;
        }
        if (Y0 == C) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + Y0.getClass().getName() + " is not supported");
    }

    @Override // ph.a
    public final void U0() {
        int i10 = b.f10284a[O0().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        Z0();
                        int i11 = this.f10282y;
                        if (i11 > 0) {
                            int[] iArr = this.A;
                            int i12 = i11 - 1;
                            iArr[i12] = iArr[i12] + 1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                e0();
                return;
            }
            d0();
            return;
        }
        X0(true);
    }

    public final void W0(ph.b bVar) {
        if (O0() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + O0() + u0());
    }

    public final String X0(boolean z10) {
        String str;
        W0(ph.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) Y0()).next();
        String str2 = (String) entry.getKey();
        String[] strArr = this.f10283z;
        int i10 = this.f10282y - 1;
        if (z10) {
            str = "<skipped>";
        } else {
            str = str2;
        }
        strArr[i10] = str;
        a1(entry.getValue());
        return str2;
    }

    public final Object Y0() {
        return this.f10281x[this.f10282y - 1];
    }

    public final Object Z0() {
        Object[] objArr = this.f10281x;
        int i10 = this.f10282y - 1;
        this.f10282y = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    @Override // ph.a
    public final void a() {
        W0(ph.b.BEGIN_ARRAY);
        a1(((j) Y0()).iterator());
        this.A[this.f10282y - 1] = 0;
    }

    public final void a1(Object obj) {
        int i10 = this.f10282y;
        Object[] objArr = this.f10281x;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            this.f10281x = Arrays.copyOf(objArr, i11);
            this.A = Arrays.copyOf(this.A, i11);
            this.f10283z = (String[]) Arrays.copyOf(this.f10283z, i11);
        }
        Object[] objArr2 = this.f10281x;
        int i12 = this.f10282y;
        this.f10282y = i12 + 1;
        objArr2[i12] = obj;
    }

    @Override // ph.a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10281x = new Object[]{C};
        this.f10282y = 1;
    }

    @Override // ph.a
    public final void d0() {
        W0(ph.b.END_ARRAY);
        Z0();
        Z0();
        int i10 = this.f10282y;
        if (i10 > 0) {
            int[] iArr = this.A;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // ph.a
    public final void e0() {
        W0(ph.b.END_OBJECT);
        this.f10283z[this.f10282y - 1] = null;
        Z0();
        Z0();
        int i10 = this.f10282y;
        if (i10 > 0) {
            int[] iArr = this.A;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // ph.a
    public final void h() {
        W0(ph.b.BEGIN_OBJECT);
        a1(new l.b.a((l.b) ((o) Y0()).f18057a.entrySet()));
    }

    @Override // ph.a
    public final String i0() {
        return m0(false);
    }

    @Override // ph.a
    public final String n0() {
        return m0(true);
    }

    @Override // ph.a
    public final boolean s0() {
        ph.b O0 = O0();
        if (O0 != ph.b.END_OBJECT && O0 != ph.b.END_ARRAY && O0 != ph.b.END_DOCUMENT) {
            return true;
        }
        return false;
    }

    @Override // ph.a
    public final String toString() {
        return a.class.getSimpleName() + u0();
    }

    @Override // ph.a
    public final boolean y0() {
        W0(ph.b.BOOLEAN);
        boolean i10 = ((p) Z0()).i();
        int i11 = this.f10282y;
        if (i11 > 0) {
            int[] iArr = this.A;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return i10;
    }
}
