package mt;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: ByteString.kt */
/* loaded from: classes2.dex */
public class k implements Serializable, Comparable<k> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final k f23745d;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final byte[] f23746a;

    /* renamed from: b, reason: collision with root package name */
    public transient int f23747b;

    /* renamed from: c, reason: collision with root package name */
    public transient String f23748c;

    /* compiled from: ByteString.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00e8, code lost:
        
            r7 = null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static k a(@NotNull String str) {
            boolean z10;
            boolean z11;
            int i10;
            int i11;
            char charAt;
            Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] bArr = mt.a.f23719a;
            Intrinsics.checkNotNullParameter(str, "<this>");
            int length = str.length();
            while (length > 0 && ((charAt = str.charAt(length - 1)) == '=' || charAt == '\n' || charAt == '\r' || charAt == ' ' || charAt == '\t')) {
                length = i11;
            }
            int i12 = (int) ((length * 6) / 8);
            byte[] bArr2 = new byte[i12];
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (true) {
                boolean z12 = true;
                if (i13 < length) {
                    char charAt2 = str.charAt(i13);
                    if ('A' <= charAt2 && charAt2 < '[') {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        i10 = charAt2 - 'A';
                    } else {
                        if ('a' <= charAt2 && charAt2 < '{') {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            i10 = charAt2 - 'G';
                        } else {
                            if ('0' > charAt2 || charAt2 >= ':') {
                                z12 = false;
                            }
                            if (z12) {
                                i10 = charAt2 + 4;
                            } else if (charAt2 != '+' && charAt2 != '-') {
                                if (charAt2 != '/' && charAt2 != '_') {
                                    if (charAt2 != '\n' && charAt2 != '\r' && charAt2 != ' ' && charAt2 != '\t') {
                                        break;
                                    }
                                    i13++;
                                } else {
                                    i10 = 63;
                                }
                            } else {
                                i10 = 62;
                            }
                        }
                    }
                    i15 = (i15 << 6) | i10;
                    i14++;
                    if (i14 % 4 == 0) {
                        int i17 = i16 + 1;
                        bArr2[i16] = (byte) (i15 >> 16);
                        int i18 = i17 + 1;
                        bArr2[i17] = (byte) (i15 >> 8);
                        bArr2[i18] = (byte) i15;
                        i16 = i18 + 1;
                    }
                    i13++;
                } else {
                    int i19 = i14 % 4;
                    if (i19 != 1) {
                        if (i19 != 2) {
                            if (i19 == 3) {
                                int i20 = i15 << 6;
                                int i21 = i16 + 1;
                                bArr2[i16] = (byte) (i20 >> 16);
                                i16 = i21 + 1;
                                bArr2[i21] = (byte) (i20 >> 8);
                            }
                        } else {
                            bArr2[i16] = (byte) ((i15 << 12) >> 16);
                            i16++;
                        }
                        if (i16 != i12) {
                            bArr2 = Arrays.copyOf(bArr2, i16);
                            Intrinsics.checkNotNullExpressionValue(bArr2, "copyOf(this, newSize)");
                        }
                    }
                }
            }
            if (bArr2 == null) {
                return null;
            }
            return new k(bArr2);
        }

        @NotNull
        public static k b(@NotNull String str) {
            boolean z10;
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (str.length() % 2 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 * 2;
                    bArr[i10] = (byte) (nt.b.a(str.charAt(i11 + 1)) + (nt.b.a(str.charAt(i11)) << 4));
                }
                return new k(bArr);
            }
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }

        @NotNull
        public static k c(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            k kVar = new k(bytes);
            kVar.f23748c = str;
            return kVar;
        }

        public static k d(byte[] bArr) {
            k kVar = k.f23745d;
            int i10 = b.f23723a;
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int length = bArr.length;
            b.b(bArr.length, 0, length);
            int i11 = length + 0;
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            zr.i.a(i11, bArr.length);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, i11);
            Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
            return new k(copyOfRange);
        }
    }

    static {
        new a();
        f23745d = new k(new byte[0]);
    }

    public k(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f23746a = data;
    }

    @NotNull
    public static final k n(@NotNull byte... data) {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] copyOf = Arrays.copyOf(data, data.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
        return new k(copyOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compareTo(k kVar) {
        k other = kVar;
        Intrinsics.checkNotNullParameter(other, "other");
        int i10 = i();
        int i11 = other.i();
        int min = Math.min(i10, i11);
        for (int i12 = 0; i12 < min; i12++) {
            int m4 = m(i12) & 255;
            int m7 = other.m(i12) & 255;
            if (m4 != m7) {
                if (m4 < m7) {
                    return -1;
                }
                return 1;
            }
        }
        if (i10 == i11) {
            return 0;
        }
        if (i10 < i11) {
        }
    }

    @NotNull
    public String d() {
        return mt.a.a(this.f23746a, mt.a.f23719a);
    }

    @NotNull
    public String e() {
        return mt.a.a(this.f23746a, mt.a.f23720b);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            int i10 = kVar.i();
            byte[] bArr = this.f23746a;
            if (i10 == bArr.length && kVar.o(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public k h(@NotNull String algorithm) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f23746a, 0, i());
        byte[] digestBytes = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(digestBytes, "digestBytes");
        return new k(digestBytes);
    }

    public int hashCode() {
        int i10 = this.f23747b;
        if (i10 == 0) {
            int hashCode = Arrays.hashCode(this.f23746a);
            this.f23747b = hashCode;
            return hashCode;
        }
        return i10;
    }

    public int i() {
        return this.f23746a.length;
    }

    @NotNull
    public String j() {
        byte[] bArr = this.f23746a;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b9 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = nt.b.f25521a;
            cArr[i10] = cArr2[(b9 >> 4) & 15];
            i10 = i11 + 1;
            cArr[i11] = cArr2[b9 & 15];
        }
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new String(cArr);
    }

    @NotNull
    public byte[] l() {
        return this.f23746a;
    }

    public byte m(int i10) {
        return this.f23746a[i10];
    }

    public boolean o(int i10, @NotNull byte[] other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 >= 0) {
            byte[] bArr = this.f23746a;
            if (i10 <= bArr.length - i12 && i11 >= 0 && i11 <= other.length - i12 && b.a(bArr, i10, other, i11, i12)) {
                return true;
            }
        }
        return false;
    }

    public boolean p(@NotNull k other, int i10) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.o(0, this.f23746a, 0, i10);
    }

    @NotNull
    public k q() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f23746a;
            if (i10 < bArr.length) {
                byte b9 = bArr[i10];
                if (b9 >= 65 && b9 <= 90) {
                    byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                    Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
                    copyOf[i10] = (byte) (b9 + 32);
                    for (int i11 = i10 + 1; i11 < copyOf.length; i11++) {
                        byte b10 = copyOf[i11];
                        if (b10 >= 65 && b10 <= 90) {
                            copyOf[i11] = (byte) (b10 + 32);
                        }
                    }
                    return new k(copyOf);
                }
                i10++;
            } else {
                return this;
            }
        }
    }

    @NotNull
    public byte[] r() {
        byte[] bArr = this.f23746a;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    @NotNull
    public final String s() {
        String str = this.f23748c;
        if (str == null) {
            byte[] l10 = l();
            Intrinsics.checkNotNullParameter(l10, "<this>");
            String str2 = new String(l10, Charsets.UTF_8);
            this.f23748c = str2;
            return str2;
        }
        return str;
    }

    public void t(@NotNull g buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        buffer.m5write(this.f23746a, 0, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x01e0, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01d9, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01cc, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01b6, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01a7, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0196, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0185, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0221, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x013b, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x012e, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x011c, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x010d, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x00fc, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x00b2, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00a7, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0098, code lost:
    
        if (r3 == 64) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0224, code lost:
    
        r4 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0224 A[EDGE_INSN: B:166:0x0224->B:62:0x0224 BREAK  A[LOOP:0: B:8:0x0012->B:108:0x0012], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0224 A[EDGE_INSN: B:216:0x0224->B:62:0x0224 BREAK  A[LOOP:0: B:8:0x0012->B:108:0x0012], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0224 A[EDGE_INSN: B:252:0x0224->B:62:0x0224 BREAK  A[LOOP:0: B:8:0x0012->B:108:0x0012], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0224 A[EDGE_INSN: B:278:0x0224->B:62:0x0224 BREAK  A[LOOP:0: B:8:0x0012->B:108:0x0012, LOOP_LABEL: LOOP:0: B:8:0x0012->B:108:0x0012], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0224 A[EDGE_INSN: B:61:0x0224->B:62:0x0224 BREAK  A[LOOP:0: B:8:0x0012->B:108:0x0012], SYNTHETIC] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        k kVar;
        int i11;
        byte b9;
        int i12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        int i13;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        int i14;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        int i15;
        boolean z33;
        boolean z34;
        boolean z35;
        byte[] bArr = this.f23746a;
        if (bArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        loop0: while (true) {
            i10 = 64;
            if (i16 >= length) {
                break;
            }
            byte b10 = bArr[i16];
            if (b10 >= 0) {
                int i19 = i17 + 1;
                if (i17 == 64) {
                    break;
                }
                if (b10 != 10 && b10 != 13) {
                    if (b10 >= 0 && b10 < 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (!z16) {
                        if (Byte.MAX_VALUE <= b10 && b10 < 160) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (!z18) {
                            z17 = false;
                            if (z17) {
                                break;
                            }
                        }
                    }
                    z17 = true;
                    if (z17) {
                    }
                }
                if (b10 == 65533) {
                    break;
                }
                if (b10 < 65536) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
                i18 += i11;
                i16++;
                while (true) {
                    i17 = i19;
                    if (i16 < length && (b9 = bArr[i16]) >= 0) {
                        i16++;
                        i19 = i17 + 1;
                        if (i17 == 64) {
                            break loop0;
                        }
                        if (b9 != 10 && b9 != 13) {
                            if (b9 >= 0 && b9 < 32) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (!z13) {
                                if (Byte.MAX_VALUE <= b9 && b9 < 160) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                if (!z15) {
                                    z14 = false;
                                    if (z14) {
                                        break loop0;
                                    }
                                }
                            }
                            z14 = true;
                            if (z14) {
                            }
                        }
                        if (b9 == 65533) {
                            break loop0;
                        }
                        if (b9 < 65536) {
                            i12 = 1;
                        } else {
                            i12 = 2;
                        }
                        i18 += i12;
                    }
                }
            } else if ((b10 >> 5) == -2) {
                int i20 = i16 + 1;
                if (length > i20) {
                    byte b11 = bArr[i20];
                    if ((b11 & 192) == 128) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (z19) {
                        int i21 = (b10 << 6) ^ (b11 ^ 3968);
                        if (i21 >= 128) {
                            int i22 = i17 + 1;
                            if (i17 == 64) {
                                break;
                            }
                            if (i21 != 10 && i21 != 13) {
                                if (i21 >= 0 && i21 < 32) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                if (!z20) {
                                    if (127 <= i21 && i21 < 160) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    if (!z22) {
                                        z21 = false;
                                        if (z21) {
                                            break;
                                        }
                                    }
                                }
                                z21 = true;
                                if (z21) {
                                }
                            }
                            if (i21 == 65533) {
                                break;
                            }
                            if (i21 < 65536) {
                                i13 = 1;
                            } else {
                                i13 = 2;
                            }
                            i18 += i13;
                            Unit unit = Unit.f21786a;
                            i16 += 2;
                            i17 = i22;
                        }
                    }
                }
            } else if ((b10 >> 4) == -2) {
                int i23 = i16 + 2;
                if (length > i23) {
                    byte b12 = bArr[i16 + 1];
                    if ((b12 & 192) == 128) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (z23) {
                        byte b13 = bArr[i23];
                        if ((b13 & 192) == 128) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        if (z24) {
                            int i24 = (b10 << 12) ^ ((b13 ^ (-123008)) ^ (b12 << 6));
                            if (i24 >= 2048) {
                                if (55296 <= i24 && i24 < 57344) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                if (!z25) {
                                    int i25 = i17 + 1;
                                    if (i17 == 64) {
                                        break;
                                    }
                                    if (i24 != 10 && i24 != 13) {
                                        if (i24 >= 0 && i24 < 32) {
                                            z26 = true;
                                        } else {
                                            z26 = false;
                                        }
                                        if (!z26) {
                                            if (127 <= i24 && i24 < 160) {
                                                z28 = true;
                                            } else {
                                                z28 = false;
                                            }
                                            if (!z28) {
                                                z27 = false;
                                                if (z27) {
                                                    break;
                                                }
                                            }
                                        }
                                        z27 = true;
                                        if (z27) {
                                        }
                                    }
                                    if (i24 == 65533) {
                                        break;
                                    }
                                    if (i24 < 65536) {
                                        i14 = 1;
                                    } else {
                                        i14 = 2;
                                    }
                                    i18 += i14;
                                    Unit unit2 = Unit.f21786a;
                                    i16 += 3;
                                    i17 = i25;
                                }
                            }
                        }
                    }
                }
            } else if ((b10 >> 3) == -2) {
                int i26 = i16 + 3;
                if (length > i26) {
                    byte b14 = bArr[i16 + 1];
                    if ((b14 & 192) == 128) {
                        z29 = true;
                    } else {
                        z29 = false;
                    }
                    if (z29) {
                        byte b15 = bArr[i16 + 2];
                        if ((b15 & 192) == 128) {
                            z30 = true;
                        } else {
                            z30 = false;
                        }
                        if (z30) {
                            byte b16 = bArr[i26];
                            if ((b16 & 192) == 128) {
                                z31 = true;
                            } else {
                                z31 = false;
                            }
                            if (z31) {
                                int i27 = (b10 << 18) ^ (((b16 ^ 3678080) ^ (b15 << 6)) ^ (b14 << 12));
                                if (i27 <= 1114111) {
                                    if (55296 <= i27 && i27 < 57344) {
                                        z32 = true;
                                    } else {
                                        z32 = false;
                                    }
                                    if (!z32) {
                                        if (i27 >= 65536) {
                                            int i28 = i17 + 1;
                                            if (i17 == 64) {
                                                break;
                                            }
                                            if (i27 != 10 && i27 != 13) {
                                                if (i27 >= 0 && i27 < 32) {
                                                    z33 = true;
                                                } else {
                                                    z33 = false;
                                                }
                                                if (!z33) {
                                                    if (127 <= i27 && i27 < 160) {
                                                        z35 = true;
                                                    } else {
                                                        z35 = false;
                                                    }
                                                    if (!z35) {
                                                        z34 = false;
                                                        if (z34) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                z34 = true;
                                                if (z34) {
                                                }
                                            }
                                            if (i27 == 65533) {
                                                break;
                                            }
                                            if (i27 < 65536) {
                                                i15 = 1;
                                            } else {
                                                i15 = 2;
                                            }
                                            i18 += i15;
                                            Unit unit3 = Unit.f21786a;
                                            i16 += 4;
                                            i17 = i28;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (i18 == -1) {
            if (bArr.length <= 64) {
                return "[hex=" + j() + ']';
            }
            StringBuilder sb2 = new StringBuilder("[size=");
            sb2.append(bArr.length);
            sb2.append(" hex=");
            int i29 = b.f23723a;
            Intrinsics.checkNotNullParameter(this, "<this>");
            if (64 == b.f23723a) {
                i10 = i();
            }
            if (i10 <= bArr.length) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i10 + 0 >= 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    if (i10 == bArr.length) {
                        kVar = this;
                    } else {
                        Intrinsics.checkNotNullParameter(bArr, "<this>");
                        zr.i.a(i10, bArr.length);
                        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, i10);
                        Intrinsics.checkNotNullExpressionValue(copyOfRange, "copyOfRange(...)");
                        kVar = new k(copyOfRange);
                    }
                    sb2.append(kVar.j());
                    sb2.append("…]");
                    return sb2.toString();
                }
                throw new IllegalArgumentException("endIndex < beginIndex".toString());
            }
            throw new IllegalArgumentException(androidx.activity.b.g(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        String s10 = s();
        String substring = s10.substring(0, i18);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String n10 = kotlin.text.n.n(kotlin.text.n.n(kotlin.text.n.n(substring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
        if (i18 < s10.length()) {
            return "[size=" + bArr.length + " text=" + n10 + "…]";
        }
        return "[text=" + n10 + ']';
    }
}
