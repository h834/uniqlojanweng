package com.google.common.io;

import ac.g;
import aj.t;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes2.dex */
public abstract class BaseEncoding {

    /* renamed from: a, reason: collision with root package name */
    public static final c f9810a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* renamed from: b, reason: collision with root package name */
    public static final b f9811b;

    /* loaded from: classes2.dex */
    public static final class DecodingException extends IOException {
        public DecodingException(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends d {

        /* renamed from: f, reason: collision with root package name */
        public final char[] f9820f;

        public b(a aVar) {
            super(aVar, null);
            boolean z10;
            this.f9820f = new char[512];
            char[] cArr = aVar.f9813b;
            if (cArr.length == 16) {
                z10 = true;
            } else {
                z10 = false;
            }
            t.q(z10);
            for (int i10 = 0; i10 < 256; i10++) {
                char[] cArr2 = this.f9820f;
                cArr2[i10] = cArr[i10 >>> 4];
                cArr2[i10 | 256] = cArr[i10 & 15];
            }
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        public final int b(byte[] bArr, CharSequence charSequence) {
            if (charSequence.length() % 2 != 1) {
                int i10 = 0;
                int i11 = 0;
                while (i10 < charSequence.length()) {
                    char charAt = charSequence.charAt(i10);
                    a aVar = this.f9821c;
                    bArr[i11] = (byte) ((aVar.a(charAt) << 4) | aVar.a(charSequence.charAt(i10 + 1)));
                    i10 += 2;
                    i11++;
                }
                return i11;
            }
            throw new DecodingException("Invalid input length " + charSequence.length());
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        public final void d(StringBuilder sb2, byte[] bArr, int i10) {
            t.A(0, 0 + i10, bArr.length);
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = bArr[0 + i11] & 255;
                char[] cArr = this.f9820f;
                sb2.append(cArr[i12]);
                sb2.append(cArr[i12 | 256]);
            }
        }

        @Override // com.google.common.io.BaseEncoding.d
        public final BaseEncoding g(a aVar, Character ch2) {
            return new b(aVar);
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends d {
        public c(String str, String str2, Character ch2) {
            this(new a(str, str2.toCharArray()), ch2);
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        public final int b(byte[] bArr, CharSequence charSequence) {
            CharSequence e10 = e(charSequence);
            int length = e10.length();
            a aVar = this.f9821c;
            if (aVar.h[length % aVar.f9816e]) {
                int i10 = 0;
                int i11 = 0;
                while (i10 < e10.length()) {
                    int i12 = i10 + 1;
                    int i13 = i12 + 1;
                    int a10 = (aVar.a(e10.charAt(i10)) << 18) | (aVar.a(e10.charAt(i12)) << 12);
                    int i14 = i11 + 1;
                    bArr[i11] = (byte) (a10 >>> 16);
                    if (i13 < e10.length()) {
                        int i15 = i13 + 1;
                        int a11 = a10 | (aVar.a(e10.charAt(i13)) << 6);
                        int i16 = i14 + 1;
                        bArr[i14] = (byte) ((a11 >>> 8) & 255);
                        if (i15 < e10.length()) {
                            int i17 = i15 + 1;
                            int a12 = a11 | aVar.a(e10.charAt(i15));
                            i11 = i16 + 1;
                            bArr[i16] = (byte) (a12 & 255);
                            i10 = i17;
                        } else {
                            i10 = i15;
                            i11 = i16;
                        }
                    } else {
                        i11 = i14;
                        i10 = i13;
                    }
                }
                return i11;
            }
            throw new DecodingException("Invalid input length " + e10.length());
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        public final void d(StringBuilder sb2, byte[] bArr, int i10) {
            int i11 = 0;
            int i12 = 0 + i10;
            t.A(0, i12, bArr.length);
            while (i10 >= 3) {
                int i13 = i11 + 1;
                int i14 = i13 + 1;
                int i15 = ((bArr[i11] & 255) << 16) | ((bArr[i13] & 255) << 8) | (bArr[i14] & 255);
                a aVar = this.f9821c;
                sb2.append(aVar.f9813b[i15 >>> 18]);
                char[] cArr = aVar.f9813b;
                sb2.append(cArr[(i15 >>> 12) & 63]);
                sb2.append(cArr[(i15 >>> 6) & 63]);
                sb2.append(cArr[i15 & 63]);
                i10 -= 3;
                i11 = i14 + 1;
            }
            if (i11 < i12) {
                f(sb2, bArr, i11, i12 - i11);
            }
        }

        @Override // com.google.common.io.BaseEncoding.d
        public final BaseEncoding g(a aVar, Character ch2) {
            return new c(aVar, ch2);
        }

        public c(a aVar, Character ch2) {
            super(aVar, ch2);
            t.q(aVar.f9813b.length == 64);
        }
    }

    /* loaded from: classes2.dex */
    public static class d extends BaseEncoding {

        /* renamed from: c, reason: collision with root package name */
        public final a f9821c;

        /* renamed from: d, reason: collision with root package name */
        public final Character f9822d;

        /* renamed from: e, reason: collision with root package name */
        public volatile BaseEncoding f9823e;

        public d(String str, String str2, Character ch2) {
            this(new a(str, str2.toCharArray()), ch2);
        }

        @Override // com.google.common.io.BaseEncoding
        public int b(byte[] bArr, CharSequence charSequence) {
            int i10;
            int i11;
            CharSequence e10 = e(charSequence);
            int length = e10.length();
            a aVar = this.f9821c;
            if (aVar.h[length % aVar.f9816e]) {
                int i12 = 0;
                int i13 = 0;
                while (i12 < e10.length()) {
                    long j10 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        i10 = aVar.f9815d;
                        i11 = aVar.f9816e;
                        if (i14 >= i11) {
                            break;
                        }
                        j10 <<= i10;
                        if (i12 + i14 < e10.length()) {
                            j10 |= aVar.a(e10.charAt(i15 + i12));
                            i15++;
                        }
                        i14++;
                    }
                    int i16 = aVar.f9817f;
                    int i17 = (i16 * 8) - (i15 * i10);
                    int i18 = (i16 - 1) * 8;
                    while (i18 >= i17) {
                        bArr[i13] = (byte) ((j10 >>> i18) & 255);
                        i18 -= 8;
                        i13++;
                    }
                    i12 += i11;
                }
                return i13;
            }
            throw new DecodingException("Invalid input length " + e10.length());
        }

        @Override // com.google.common.io.BaseEncoding
        public void d(StringBuilder sb2, byte[] bArr, int i10) {
            t.A(0, 0 + i10, bArr.length);
            int i11 = 0;
            while (i11 < i10) {
                a aVar = this.f9821c;
                f(sb2, bArr, 0 + i11, Math.min(aVar.f9817f, i10 - i11));
                i11 += aVar.f9817f;
            }
        }

        @Override // com.google.common.io.BaseEncoding
        public final CharSequence e(CharSequence charSequence) {
            Character ch2 = this.f9822d;
            if (ch2 == null) {
                return charSequence;
            }
            char charValue = ch2.charValue();
            int length = charSequence.length();
            do {
                length--;
                if (length < 0) {
                    break;
                }
            } while (charSequence.charAt(length) == charValue);
            return charSequence.subSequence(0, length + 1);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!this.f9821c.equals(dVar.f9821c) || !Objects.equals(this.f9822d, dVar.f9822d)) {
                return false;
            }
            return true;
        }

        public final void f(StringBuilder sb2, byte[] bArr, int i10, int i11) {
            boolean z10;
            t.A(i10, i10 + i11, bArr.length);
            a aVar = this.f9821c;
            int i12 = 0;
            if (i11 <= aVar.f9817f) {
                z10 = true;
            } else {
                z10 = false;
            }
            t.q(z10);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | (bArr[i10 + i13] & 255)) << 8;
            }
            int i14 = aVar.f9815d;
            int i15 = ((i11 + 1) * 8) - i14;
            while (i12 < i11 * 8) {
                sb2.append(aVar.f9813b[((int) (j10 >>> (i15 - i12))) & aVar.f9814c]);
                i12 += i14;
            }
            Character ch2 = this.f9822d;
            if (ch2 != null) {
                while (i12 < aVar.f9817f * 8) {
                    sb2.append(ch2.charValue());
                    i12 += i14;
                }
            }
        }

        public BaseEncoding g(a aVar, Character ch2) {
            return new d(aVar, ch2);
        }

        public final BaseEncoding h() {
            boolean z10;
            int i10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            BaseEncoding baseEncoding = this.f9823e;
            if (baseEncoding == null) {
                a aVar = this.f9821c;
                char[] cArr = aVar.f9813b;
                int length = cArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        char c10 = cArr[i11];
                        if (c10 >= 'a' && c10 <= 'z') {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    int length2 = cArr.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 < length2) {
                            char c11 = cArr[i12];
                            if (c11 >= 'A' && c11 <= 'Z') {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                z11 = true;
                                break;
                            }
                            i12++;
                        } else {
                            z11 = false;
                            break;
                        }
                    }
                    t.D("Cannot call upperCase() on a mixed-case alphabet", !z11);
                    char[] cArr2 = new char[cArr.length];
                    for (int i13 = 0; i13 < cArr.length; i13++) {
                        char c12 = cArr[i13];
                        if (c12 >= 'a' && c12 <= 'z') {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            c12 = (char) (c12 ^ ' ');
                        }
                        cArr2[i13] = c12;
                    }
                    a aVar2 = new a(a0.a.n(new StringBuilder(), aVar.f9812a, ".upperCase()"), cArr2);
                    if (aVar.f9819i && !aVar2.f9819i) {
                        byte[] bArr = aVar2.f9818g;
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i10 = 65; i10 <= 90; i10++) {
                            int i14 = i10 | 32;
                            byte b9 = bArr[i10];
                            byte b10 = bArr[i14];
                            if (b9 == -1) {
                                copyOf[i10] = b10;
                            } else {
                                if (b10 == -1) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                char c13 = (char) i10;
                                char c14 = (char) i14;
                                if (z12) {
                                    copyOf[i14] = b9;
                                } else {
                                    throw new IllegalStateException(g.u("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c13), Character.valueOf(c14)));
                                }
                            }
                        }
                        aVar = new a(a0.a.n(new StringBuilder(), aVar2.f9812a, ".ignoreCase()"), aVar2.f9813b, copyOf, true);
                    } else {
                        aVar = aVar2;
                    }
                }
                if (aVar == this.f9821c) {
                    baseEncoding = this;
                } else {
                    baseEncoding = g(aVar, this.f9822d);
                }
                this.f9823e = baseEncoding;
            }
            return baseEncoding;
        }

        public final int hashCode() {
            return this.f9821c.hashCode() ^ Objects.hashCode(this.f9822d);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            a aVar = this.f9821c;
            sb2.append(aVar);
            if (8 % aVar.f9815d != 0) {
                Character ch2 = this.f9822d;
                if (ch2 == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(ch2);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        public d(a aVar, Character ch2) {
            aVar.getClass();
            this.f9821c = aVar;
            boolean z10 = true;
            if (ch2 != null) {
                char charValue = ch2.charValue();
                byte[] bArr = aVar.f9818g;
                if (charValue < bArr.length && bArr[charValue] != -1) {
                    z10 = false;
                }
            }
            t.k(ch2, "Padding character %s was already in alphabet", z10);
            this.f9822d = ch2;
        }
    }

    static {
        new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
        new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        f9811b = new b(new a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public final byte[] a(String str) {
        try {
            int length = (int) (((((d) this).f9821c.f9815d * r6.length()) + 7) / 8);
            byte[] bArr = new byte[length];
            int b9 = b(bArr, e(str));
            if (b9 != length) {
                byte[] bArr2 = new byte[b9];
                System.arraycopy(bArr, 0, bArr2, 0, b9);
                return bArr2;
            }
            return bArr;
        } catch (DecodingException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract int b(byte[] bArr, CharSequence charSequence);

    public final String c(byte[] bArr) {
        int length = bArr.length;
        t.A(0, length + 0, bArr.length);
        a aVar = ((d) this).f9821c;
        StringBuilder sb2 = new StringBuilder(zd.b.a(length, aVar.f9817f, RoundingMode.CEILING) * aVar.f9816e);
        try {
            d(sb2, bArr, length);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public abstract void d(StringBuilder sb2, byte[] bArr, int i10);

    public abstract CharSequence e(CharSequence charSequence);

    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f9812a;

        /* renamed from: b, reason: collision with root package name */
        public final char[] f9813b;

        /* renamed from: c, reason: collision with root package name */
        public final int f9814c;

        /* renamed from: d, reason: collision with root package name */
        public final int f9815d;

        /* renamed from: e, reason: collision with root package name */
        public final int f9816e;

        /* renamed from: f, reason: collision with root package name */
        public final int f9817f;

        /* renamed from: g, reason: collision with root package name */
        public final byte[] f9818g;
        public final boolean[] h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f9819i;

        public a(String str, char[] cArr, byte[] bArr, boolean z10) {
            str.getClass();
            this.f9812a = str;
            cArr.getClass();
            this.f9813b = cArr;
            try {
                int b9 = zd.b.b(cArr.length, RoundingMode.UNNECESSARY);
                this.f9815d = b9;
                int numberOfTrailingZeros = Integer.numberOfTrailingZeros(b9);
                int i10 = 1 << (3 - numberOfTrailingZeros);
                this.f9816e = i10;
                this.f9817f = b9 >> numberOfTrailingZeros;
                this.f9814c = cArr.length - 1;
                this.f9818g = bArr;
                boolean[] zArr = new boolean[i10];
                for (int i11 = 0; i11 < this.f9817f; i11++) {
                    zArr[zd.b.a(i11 * 8, this.f9815d, RoundingMode.CEILING)] = true;
                }
                this.h = zArr;
                this.f9819i = z10;
            } catch (ArithmeticException e10) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
            }
        }

        public final int a(char c10) {
            if (c10 <= 127) {
                byte b9 = this.f9818g[c10];
                if (b9 == -1) {
                    if (c10 > ' ' && c10 != 127) {
                        throw new DecodingException("Unrecognized character: " + c10);
                    }
                    throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c10));
                }
                return b9;
            }
            throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c10));
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f9819i != aVar.f9819i || !Arrays.equals(this.f9813b, aVar.f9813b)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int i10;
            int hashCode = Arrays.hashCode(this.f9813b);
            if (this.f9819i) {
                i10 = 1231;
            } else {
                i10 = 1237;
            }
            return hashCode + i10;
        }

        public final String toString() {
            return this.f9812a;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public a(String str, char[] cArr) {
            this(str, cArr, r1, false);
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i10 = 0; i10 < cArr.length; i10++) {
                char c10 = cArr[i10];
                if (c10 < 128) {
                    if (bArr[c10] == -1) {
                        bArr[c10] = (byte) i10;
                    } else {
                        throw new IllegalArgumentException(g.u("Duplicate character: %s", Character.valueOf(c10)));
                    }
                } else {
                    throw new IllegalArgumentException(g.u("Non-ASCII character: %s", Character.valueOf(c10)));
                }
            }
        }
    }
}
