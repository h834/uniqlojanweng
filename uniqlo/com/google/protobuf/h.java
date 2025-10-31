package com.google.protobuf;

import com.google.android.gms.common.api.a;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.g;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: CodedInputStream.java */
/* loaded from: classes2.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public int f10392a;

    /* renamed from: b, reason: collision with root package name */
    public int f10393b = 100;

    /* renamed from: c, reason: collision with root package name */
    public int f10394c = a.e.API_PRIORITY_OTHER;

    /* renamed from: d, reason: collision with root package name */
    public i f10395d;

    /* compiled from: CodedInputStream.java */
    /* loaded from: classes2.dex */
    public static final class a extends h {

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f10396e;

        /* renamed from: f, reason: collision with root package name */
        public int f10397f;

        /* renamed from: g, reason: collision with root package name */
        public int f10398g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public final int f10399i;

        /* renamed from: j, reason: collision with root package name */
        public int f10400j;

        /* renamed from: k, reason: collision with root package name */
        public int f10401k = a.e.API_PRIORITY_OTHER;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f10396e = bArr;
            this.f10397f = i11 + i10;
            this.h = i10;
            this.f10399i = i10;
        }

        public final int A() {
            int i10 = this.h;
            if (this.f10397f - i10 >= 4) {
                this.h = i10 + 4;
                byte[] bArr = this.f10396e;
                return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
            }
            throw InvalidProtocolBufferException.e();
        }

        public final long B() {
            int i10 = this.h;
            if (this.f10397f - i10 >= 8) {
                this.h = i10 + 8;
                byte[] bArr = this.f10396e;
                return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
            }
            throw InvalidProtocolBufferException.e();
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r3[r2] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int C() {
            int i10;
            int i11 = this.h;
            int i12 = this.f10397f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f10396e;
                byte b9 = bArr[i11];
                if (b9 >= 0) {
                    this.h = i13;
                    return b9;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i13 + 1;
                    int i15 = b9 ^ (bArr[i13] << 7);
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i14 + 1;
                        int i17 = i15 ^ (bArr[i14] << 14);
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            i14 = i16 + 1;
                            int i18 = i17 ^ (bArr[i16] << 21);
                            if (i18 < 0) {
                                i10 = i18 ^ (-2080896);
                            } else {
                                i16 = i14 + 1;
                                byte b10 = bArr[i14];
                                i10 = (i18 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i14 = i16 + 1;
                                    if (bArr[i16] < 0) {
                                        i16 = i14 + 1;
                                        if (bArr[i14] < 0) {
                                            i14 = i16 + 1;
                                            if (bArr[i16] < 0) {
                                                i16 = i14 + 1;
                                                if (bArr[i14] < 0) {
                                                    i14 = i16 + 1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i14 = i16;
                    }
                    this.h = i14;
                    return i10;
                }
            }
            return (int) E();
        }

        public final long D() {
            long j10;
            long j11;
            long j12;
            int i10;
            int i11 = this.h;
            int i12 = this.f10397f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f10396e;
                byte b9 = bArr[i11];
                if (b9 >= 0) {
                    this.h = i13;
                    return b9;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i13 + 1;
                    int i15 = b9 ^ (bArr[i13] << 7);
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i14 + 1;
                        int i17 = i15 ^ (bArr[i14] << 14);
                        if (i17 >= 0) {
                            j10 = i17 ^ 16256;
                        } else {
                            i14 = i16 + 1;
                            int i18 = i17 ^ (bArr[i16] << 21);
                            if (i18 < 0) {
                                i10 = i18 ^ (-2080896);
                            } else {
                                long j13 = i18;
                                int i19 = i14 + 1;
                                long j14 = (bArr[i14] << 28) ^ j13;
                                if (j14 >= 0) {
                                    j11 = j14 ^ 266354560;
                                    i14 = i19;
                                } else {
                                    int i20 = i19 + 1;
                                    long j15 = j14 ^ (bArr[i19] << 35);
                                    if (j15 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        i16 = i20 + 1;
                                        long j16 = j15 ^ (bArr[i20] << 42);
                                        if (j16 >= 0) {
                                            j10 = j16 ^ 4363953127296L;
                                        } else {
                                            i20 = i16 + 1;
                                            j15 = j16 ^ (bArr[i16] << 49);
                                            if (j15 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                i16 = i20 + 1;
                                                j10 = (j15 ^ (bArr[i20] << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    i20 = i16 + 1;
                                                    if (bArr[i16] >= 0) {
                                                        j11 = j10;
                                                        i14 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j11 = j12 ^ j15;
                                    i14 = i20;
                                }
                                this.h = i14;
                                return j11;
                            }
                        }
                        i14 = i16;
                        j11 = j10;
                        this.h = i14;
                        return j11;
                    }
                    j11 = i10;
                    this.h = i14;
                    return j11;
                }
            }
            return E();
        }

        public final long E() {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.h;
                if (i11 != this.f10397f) {
                    this.h = i11 + 1;
                    j10 |= (r3 & Byte.MAX_VALUE) << i10;
                    if ((this.f10396e[i11] & 128) == 0) {
                        return j10;
                    }
                } else {
                    throw InvalidProtocolBufferException.e();
                }
            }
            throw InvalidProtocolBufferException.c();
        }

        public final void F(int i10) {
            if (i10 >= 0) {
                int i11 = this.f10397f;
                int i12 = this.h;
                if (i10 <= i11 - i12) {
                    this.h = i12 + i10;
                    return;
                }
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.d();
            }
            throw InvalidProtocolBufferException.e();
        }

        @Override // com.google.protobuf.h
        public final void a(int i10) {
            if (this.f10400j == i10) {
            } else {
                throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // com.google.protobuf.h
        public final int b() {
            return this.h - this.f10399i;
        }

        @Override // com.google.protobuf.h
        public final boolean c() {
            if (this.h == this.f10397f) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.h
        public final void e(int i10) {
            this.f10401k = i10;
            int i11 = this.f10397f + this.f10398g;
            this.f10397f = i11;
            int i12 = i11 - this.f10399i;
            if (i12 > i10) {
                int i13 = i12 - i10;
                this.f10398g = i13;
                this.f10397f = i11 - i13;
                return;
            }
            this.f10398g = 0;
        }

        @Override // com.google.protobuf.h
        public final int f(int i10) {
            if (i10 >= 0) {
                int i11 = this.h;
                int i12 = this.f10399i;
                int i13 = (i11 - i12) + i10;
                if (i13 >= 0) {
                    int i14 = this.f10401k;
                    if (i13 <= i14) {
                        this.f10401k = i13;
                        int i15 = this.f10397f + this.f10398g;
                        this.f10397f = i15;
                        int i16 = i15 - i12;
                        if (i16 > i13) {
                            int i17 = i16 - i13;
                            this.f10398g = i17;
                            this.f10397f = i15 - i17;
                        } else {
                            this.f10398g = 0;
                        }
                        return i14;
                    }
                    throw InvalidProtocolBufferException.e();
                }
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // com.google.protobuf.h
        public final boolean g() {
            if (D() != 0) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.h
        public final g.f h() {
            byte[] bArr;
            int C = C();
            byte[] bArr2 = this.f10396e;
            if (C > 0) {
                int i10 = this.f10397f;
                int i11 = this.h;
                if (C <= i10 - i11) {
                    g.f i12 = g.i(bArr2, i11, C);
                    this.h += C;
                    return i12;
                }
            }
            if (C == 0) {
                return g.f10379b;
            }
            if (C > 0) {
                int i13 = this.f10397f;
                int i14 = this.h;
                if (C <= i13 - i14) {
                    int i15 = C + i14;
                    this.h = i15;
                    bArr = Arrays.copyOfRange(bArr2, i14, i15);
                    g.f fVar = g.f10379b;
                    return new g.f(bArr);
                }
            }
            if (C <= 0) {
                if (C == 0) {
                    bArr = w.f10491b;
                    g.f fVar2 = g.f10379b;
                    return new g.f(bArr);
                }
                throw InvalidProtocolBufferException.d();
            }
            throw InvalidProtocolBufferException.e();
        }

        @Override // com.google.protobuf.h
        public final double i() {
            return Double.longBitsToDouble(B());
        }

        @Override // com.google.protobuf.h
        public final int j() {
            return C();
        }

        @Override // com.google.protobuf.h
        public final int k() {
            return A();
        }

        @Override // com.google.protobuf.h
        public final long l() {
            return B();
        }

        @Override // com.google.protobuf.h
        public final float m() {
            return Float.intBitsToFloat(A());
        }

        @Override // com.google.protobuf.h
        public final int n() {
            return C();
        }

        @Override // com.google.protobuf.h
        public final long o() {
            return D();
        }

        @Override // com.google.protobuf.h
        public final int p() {
            return A();
        }

        @Override // com.google.protobuf.h
        public final long q() {
            return B();
        }

        @Override // com.google.protobuf.h
        public final int r() {
            int C = C();
            return (-(C & 1)) ^ (C >>> 1);
        }

        @Override // com.google.protobuf.h
        public final long s() {
            long D = D();
            return (-(D & 1)) ^ (D >>> 1);
        }

        @Override // com.google.protobuf.h
        public final String t() {
            int C = C();
            if (C > 0) {
                int i10 = this.f10397f;
                int i11 = this.h;
                if (C <= i10 - i11) {
                    String str = new String(this.f10396e, i11, C, w.f10490a);
                    this.h += C;
                    return str;
                }
            }
            if (C == 0) {
                return "";
            }
            if (C < 0) {
                throw InvalidProtocolBufferException.d();
            }
            throw InvalidProtocolBufferException.e();
        }

        @Override // com.google.protobuf.h
        public final String u() {
            int C = C();
            if (C > 0) {
                int i10 = this.f10397f;
                int i11 = this.h;
                if (C <= i10 - i11) {
                    String a10 = m1.f10444a.a(this.f10396e, i11, C);
                    this.h += C;
                    return a10;
                }
            }
            if (C == 0) {
                return "";
            }
            if (C <= 0) {
                throw InvalidProtocolBufferException.d();
            }
            throw InvalidProtocolBufferException.e();
        }

        @Override // com.google.protobuf.h
        public final int v() {
            if (c()) {
                this.f10400j = 0;
                return 0;
            }
            int C = C();
            this.f10400j = C;
            if ((C >>> 3) != 0) {
                return C;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }

        @Override // com.google.protobuf.h
        public final int w() {
            return C();
        }

        @Override // com.google.protobuf.h
        public final long x() {
            return D();
        }

        @Override // com.google.protobuf.h
        public final boolean y(int i10) {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                return false;
                            }
                            if (i11 == 5) {
                                F(4);
                                return true;
                            }
                            int i13 = InvalidProtocolBufferException.f10326c;
                            throw new InvalidProtocolBufferException.InvalidWireTypeException();
                        }
                        z();
                        a(((i10 >>> 3) << 3) | 4);
                        return true;
                    }
                    F(C());
                    return true;
                }
                F(8);
                return true;
            }
            int i14 = this.f10397f - this.h;
            byte[] bArr = this.f10396e;
            if (i14 >= 10) {
                while (i12 < 10) {
                    int i15 = this.h;
                    this.h = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw InvalidProtocolBufferException.c();
            }
            while (i12 < 10) {
                int i16 = this.h;
                if (i16 != this.f10397f) {
                    this.h = i16 + 1;
                    if (bArr[i16] < 0) {
                        i12++;
                    }
                } else {
                    throw InvalidProtocolBufferException.e();
                }
            }
            throw InvalidProtocolBufferException.c();
            return true;
        }
    }

    /* compiled from: CodedInputStream.java */
    /* loaded from: classes2.dex */
    public static final class b extends h {

        /* renamed from: e, reason: collision with root package name */
        public final InputStream f10402e;

        /* renamed from: f, reason: collision with root package name */
        public final byte[] f10403f;

        /* renamed from: g, reason: collision with root package name */
        public int f10404g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f10405i;

        /* renamed from: j, reason: collision with root package name */
        public int f10406j;

        /* renamed from: k, reason: collision with root package name */
        public int f10407k;

        /* renamed from: l, reason: collision with root package name */
        public int f10408l = a.e.API_PRIORITY_OTHER;

        public b(InputStream inputStream) {
            Charset charset = w.f10490a;
            if (inputStream != null) {
                this.f10402e = inputStream;
                this.f10403f = new byte[4096];
                this.f10404g = 0;
                this.f10405i = 0;
                this.f10407k = 0;
                return;
            }
            throw new NullPointerException("input");
        }

        public final byte[] A(int i10) {
            byte[] B = B(i10);
            if (B != null) {
                return B;
            }
            int i11 = this.f10405i;
            int i12 = this.f10404g;
            int i13 = i12 - i11;
            this.f10407k += i12;
            this.f10405i = 0;
            this.f10404g = 0;
            ArrayList C = C(i10 - i13);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f10403f, i11, bArr, 0, i13);
            Iterator it = C.iterator();
            while (it.hasNext()) {
                byte[] bArr2 = (byte[]) it.next();
                System.arraycopy(bArr2, 0, bArr, i13, bArr2.length);
                i13 += bArr2.length;
            }
            return bArr;
        }

        public final byte[] B(int i10) {
            if (i10 == 0) {
                return w.f10491b;
            }
            if (i10 >= 0) {
                int i11 = this.f10407k;
                int i12 = this.f10405i;
                int i13 = i11 + i12 + i10;
                if (i13 - this.f10394c <= 0) {
                    int i14 = this.f10408l;
                    if (i13 <= i14) {
                        int i15 = this.f10404g - i12;
                        int i16 = i10 - i15;
                        InputStream inputStream = this.f10402e;
                        if (i16 >= 4096) {
                            try {
                                if (i16 > inputStream.available()) {
                                    return null;
                                }
                            } catch (InvalidProtocolBufferException e10) {
                                e10.f10328b = true;
                                throw e10;
                            }
                        }
                        byte[] bArr = new byte[i10];
                        System.arraycopy(this.f10403f, this.f10405i, bArr, 0, i15);
                        this.f10407k += this.f10404g;
                        this.f10405i = 0;
                        this.f10404g = 0;
                        while (i15 < i10) {
                            try {
                                int read = inputStream.read(bArr, i15, i10 - i15);
                                if (read != -1) {
                                    this.f10407k += read;
                                    i15 += read;
                                } else {
                                    throw InvalidProtocolBufferException.e();
                                }
                            } catch (InvalidProtocolBufferException e11) {
                                e11.f10328b = true;
                                throw e11;
                            }
                        }
                        return bArr;
                    }
                    K((i14 - i11) - i12);
                    throw InvalidProtocolBufferException.e();
                }
                throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw InvalidProtocolBufferException.d();
        }

        public final ArrayList C(int i10) {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int min = Math.min(i10, 4096);
                byte[] bArr = new byte[min];
                int i11 = 0;
                while (i11 < min) {
                    int read = this.f10402e.read(bArr, i11, min - i11);
                    if (read != -1) {
                        this.f10407k += read;
                        i11 += read;
                    } else {
                        throw InvalidProtocolBufferException.e();
                    }
                }
                i10 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int D() {
            int i10 = this.f10405i;
            if (this.f10404g - i10 < 4) {
                J(4);
                i10 = this.f10405i;
            }
            this.f10405i = i10 + 4;
            byte[] bArr = this.f10403f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long E() {
            int i10 = this.f10405i;
            if (this.f10404g - i10 < 8) {
                J(8);
                i10 = this.f10405i;
            }
            this.f10405i = i10 + 8;
            byte[] bArr = this.f10403f;
            return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r3[r2] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int F() {
            int i10;
            int i11 = this.f10405i;
            int i12 = this.f10404g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f10403f;
                byte b9 = bArr[i11];
                if (b9 >= 0) {
                    this.f10405i = i13;
                    return b9;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i13 + 1;
                    int i15 = b9 ^ (bArr[i13] << 7);
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i14 + 1;
                        int i17 = i15 ^ (bArr[i14] << 14);
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            i14 = i16 + 1;
                            int i18 = i17 ^ (bArr[i16] << 21);
                            if (i18 < 0) {
                                i10 = i18 ^ (-2080896);
                            } else {
                                i16 = i14 + 1;
                                byte b10 = bArr[i14];
                                i10 = (i18 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i14 = i16 + 1;
                                    if (bArr[i16] < 0) {
                                        i16 = i14 + 1;
                                        if (bArr[i14] < 0) {
                                            i14 = i16 + 1;
                                            if (bArr[i16] < 0) {
                                                i16 = i14 + 1;
                                                if (bArr[i14] < 0) {
                                                    i14 = i16 + 1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i14 = i16;
                    }
                    this.f10405i = i14;
                    return i10;
                }
            }
            return (int) H();
        }

        public final long G() {
            long j10;
            long j11;
            long j12;
            int i10;
            int i11 = this.f10405i;
            int i12 = this.f10404g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f10403f;
                byte b9 = bArr[i11];
                if (b9 >= 0) {
                    this.f10405i = i13;
                    return b9;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i13 + 1;
                    int i15 = b9 ^ (bArr[i13] << 7);
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i14 + 1;
                        int i17 = i15 ^ (bArr[i14] << 14);
                        if (i17 >= 0) {
                            j10 = i17 ^ 16256;
                        } else {
                            i14 = i16 + 1;
                            int i18 = i17 ^ (bArr[i16] << 21);
                            if (i18 < 0) {
                                i10 = i18 ^ (-2080896);
                            } else {
                                long j13 = i18;
                                int i19 = i14 + 1;
                                long j14 = (bArr[i14] << 28) ^ j13;
                                if (j14 >= 0) {
                                    j11 = j14 ^ 266354560;
                                    i14 = i19;
                                } else {
                                    int i20 = i19 + 1;
                                    long j15 = j14 ^ (bArr[i19] << 35);
                                    if (j15 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        i16 = i20 + 1;
                                        long j16 = j15 ^ (bArr[i20] << 42);
                                        if (j16 >= 0) {
                                            j10 = j16 ^ 4363953127296L;
                                        } else {
                                            i20 = i16 + 1;
                                            j15 = j16 ^ (bArr[i16] << 49);
                                            if (j15 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                i16 = i20 + 1;
                                                j10 = (j15 ^ (bArr[i20] << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    i20 = i16 + 1;
                                                    if (bArr[i16] >= 0) {
                                                        j11 = j10;
                                                        i14 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j11 = j12 ^ j15;
                                    i14 = i20;
                                }
                                this.f10405i = i14;
                                return j11;
                            }
                        }
                        i14 = i16;
                        j11 = j10;
                        this.f10405i = i14;
                        return j11;
                    }
                    j11 = i10;
                    this.f10405i = i14;
                    return j11;
                }
            }
            return H();
        }

        public final long H() {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f10405i == this.f10404g) {
                    J(1);
                }
                int i11 = this.f10405i;
                this.f10405i = i11 + 1;
                j10 |= (r3 & Byte.MAX_VALUE) << i10;
                if ((this.f10403f[i11] & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.c();
        }

        public final void I() {
            int i10 = this.f10404g + this.h;
            this.f10404g = i10;
            int i11 = this.f10407k + i10;
            int i12 = this.f10408l;
            if (i11 > i12) {
                int i13 = i11 - i12;
                this.h = i13;
                this.f10404g = i10 - i13;
                return;
            }
            this.h = 0;
        }

        public final void J(int i10) {
            if (!L(i10)) {
                if (i10 > (this.f10394c - this.f10407k) - this.f10405i) {
                    throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                throw InvalidProtocolBufferException.e();
            }
        }

        public final void K(int i10) {
            int i11 = this.f10404g;
            int i12 = this.f10405i;
            if (i10 <= i11 - i12 && i10 >= 0) {
                this.f10405i = i12 + i10;
                return;
            }
            InputStream inputStream = this.f10402e;
            if (i10 >= 0) {
                int i13 = this.f10407k;
                int i14 = i13 + i12;
                int i15 = i14 + i10;
                int i16 = this.f10408l;
                if (i15 <= i16) {
                    this.f10407k = i14;
                    int i17 = i11 - i12;
                    this.f10404g = 0;
                    this.f10405i = 0;
                    while (i17 < i10) {
                        long j10 = i10 - i17;
                        try {
                            try {
                                long skip = inputStream.skip(j10);
                                if (skip >= 0 && skip <= j10) {
                                    if (skip == 0) {
                                        break;
                                    } else {
                                        i17 += (int) skip;
                                    }
                                } else {
                                    throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                                }
                            } catch (InvalidProtocolBufferException e10) {
                                e10.f10328b = true;
                                throw e10;
                            }
                        } catch (Throwable th2) {
                            this.f10407k += i17;
                            I();
                            throw th2;
                        }
                    }
                    this.f10407k += i17;
                    I();
                    if (i17 < i10) {
                        int i18 = this.f10404g;
                        int i19 = i18 - this.f10405i;
                        this.f10405i = i18;
                        J(1);
                        while (true) {
                            int i20 = i10 - i19;
                            int i21 = this.f10404g;
                            if (i20 > i21) {
                                i19 += i21;
                                this.f10405i = i21;
                                J(1);
                            } else {
                                this.f10405i = i20;
                                return;
                            }
                        }
                    }
                } else {
                    K((i16 - i13) - i12);
                    throw InvalidProtocolBufferException.e();
                }
            } else {
                throw InvalidProtocolBufferException.d();
            }
        }

        public final boolean L(int i10) {
            int i11 = this.f10405i;
            int i12 = i11 + i10;
            int i13 = this.f10404g;
            if (i12 > i13) {
                int i14 = this.f10394c;
                int i15 = this.f10407k;
                if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f10408l) {
                    return false;
                }
                byte[] bArr = this.f10403f;
                if (i11 > 0) {
                    if (i13 > i11) {
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.f10407k += i11;
                    this.f10404g -= i11;
                    this.f10405i = 0;
                }
                int i16 = this.f10404g;
                int min = Math.min(bArr.length - i16, (this.f10394c - this.f10407k) - i16);
                InputStream inputStream = this.f10402e;
                try {
                    int read = inputStream.read(bArr, i16, min);
                    if (read != 0 && read >= -1 && read <= bArr.length) {
                        if (read <= 0) {
                            return false;
                        }
                        this.f10404g += read;
                        I();
                        if (this.f10404g >= i10) {
                            return true;
                        }
                        return L(i10);
                    }
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                } catch (InvalidProtocolBufferException e10) {
                    e10.f10328b = true;
                    throw e10;
                }
            }
            throw new IllegalStateException(androidx.activity.b.c("refillBuffer() called when ", i10, " bytes were already available in buffer"));
        }

        @Override // com.google.protobuf.h
        public final void a(int i10) {
            if (this.f10406j == i10) {
            } else {
                throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // com.google.protobuf.h
        public final int b() {
            return this.f10407k + this.f10405i;
        }

        @Override // com.google.protobuf.h
        public final boolean c() {
            if (this.f10405i == this.f10404g && !L(1)) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.h
        public final void e(int i10) {
            this.f10408l = i10;
            I();
        }

        @Override // com.google.protobuf.h
        public final int f(int i10) {
            if (i10 >= 0) {
                int i11 = this.f10407k + this.f10405i + i10;
                int i12 = this.f10408l;
                if (i11 <= i12) {
                    this.f10408l = i11;
                    I();
                    return i12;
                }
                throw InvalidProtocolBufferException.e();
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // com.google.protobuf.h
        public final boolean g() {
            if (G() != 0) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.h
        public final g.f h() {
            int F = F();
            int i10 = this.f10404g;
            int i11 = this.f10405i;
            int i12 = i10 - i11;
            byte[] bArr = this.f10403f;
            if (F <= i12 && F > 0) {
                g.f i13 = g.i(bArr, i11, F);
                this.f10405i += F;
                return i13;
            }
            if (F == 0) {
                return g.f10379b;
            }
            if (F >= 0) {
                byte[] B = B(F);
                if (B != null) {
                    return g.i(B, 0, B.length);
                }
                int i14 = this.f10405i;
                int i15 = this.f10404g;
                int i16 = i15 - i14;
                this.f10407k += i15;
                this.f10405i = 0;
                this.f10404g = 0;
                ArrayList C = C(F - i16);
                byte[] bArr2 = new byte[F];
                System.arraycopy(bArr, i14, bArr2, 0, i16);
                Iterator it = C.iterator();
                while (it.hasNext()) {
                    byte[] bArr3 = (byte[]) it.next();
                    System.arraycopy(bArr3, 0, bArr2, i16, bArr3.length);
                    i16 += bArr3.length;
                }
                g.f fVar = g.f10379b;
                return new g.f(bArr2);
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // com.google.protobuf.h
        public final double i() {
            return Double.longBitsToDouble(E());
        }

        @Override // com.google.protobuf.h
        public final int j() {
            return F();
        }

        @Override // com.google.protobuf.h
        public final int k() {
            return D();
        }

        @Override // com.google.protobuf.h
        public final long l() {
            return E();
        }

        @Override // com.google.protobuf.h
        public final float m() {
            return Float.intBitsToFloat(D());
        }

        @Override // com.google.protobuf.h
        public final int n() {
            return F();
        }

        @Override // com.google.protobuf.h
        public final long o() {
            return G();
        }

        @Override // com.google.protobuf.h
        public final int p() {
            return D();
        }

        @Override // com.google.protobuf.h
        public final long q() {
            return E();
        }

        @Override // com.google.protobuf.h
        public final int r() {
            int F = F();
            return (-(F & 1)) ^ (F >>> 1);
        }

        @Override // com.google.protobuf.h
        public final long s() {
            long G = G();
            return (-(G & 1)) ^ (G >>> 1);
        }

        @Override // com.google.protobuf.h
        public final String t() {
            int F = F();
            byte[] bArr = this.f10403f;
            if (F > 0) {
                int i10 = this.f10404g;
                int i11 = this.f10405i;
                if (F <= i10 - i11) {
                    String str = new String(bArr, i11, F, w.f10490a);
                    this.f10405i += F;
                    return str;
                }
            }
            if (F == 0) {
                return "";
            }
            if (F >= 0) {
                if (F <= this.f10404g) {
                    J(F);
                    String str2 = new String(bArr, this.f10405i, F, w.f10490a);
                    this.f10405i += F;
                    return str2;
                }
                return new String(A(F), w.f10490a);
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // com.google.protobuf.h
        public final String u() {
            int F = F();
            int i10 = this.f10405i;
            int i11 = this.f10404g;
            int i12 = i11 - i10;
            byte[] bArr = this.f10403f;
            if (F <= i12 && F > 0) {
                this.f10405i = i10 + F;
            } else {
                if (F == 0) {
                    return "";
                }
                if (F >= 0) {
                    i10 = 0;
                    if (F <= i11) {
                        J(F);
                        this.f10405i = F + 0;
                    } else {
                        bArr = A(F);
                    }
                } else {
                    throw InvalidProtocolBufferException.d();
                }
            }
            return m1.f10444a.a(bArr, i10, F);
        }

        @Override // com.google.protobuf.h
        public final int v() {
            if (c()) {
                this.f10406j = 0;
                return 0;
            }
            int F = F();
            this.f10406j = F;
            if ((F >>> 3) != 0) {
                return F;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }

        @Override // com.google.protobuf.h
        public final int w() {
            return F();
        }

        @Override // com.google.protobuf.h
        public final long x() {
            return G();
        }

        @Override // com.google.protobuf.h
        public final boolean y(int i10) {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                return false;
                            }
                            if (i11 == 5) {
                                K(4);
                                return true;
                            }
                            int i13 = InvalidProtocolBufferException.f10326c;
                            throw new InvalidProtocolBufferException.InvalidWireTypeException();
                        }
                        z();
                        a(((i10 >>> 3) << 3) | 4);
                        return true;
                    }
                    K(F());
                    return true;
                }
                K(8);
                return true;
            }
            int i14 = this.f10404g - this.f10405i;
            byte[] bArr = this.f10403f;
            if (i14 >= 10) {
                while (i12 < 10) {
                    int i15 = this.f10405i;
                    this.f10405i = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw InvalidProtocolBufferException.c();
            }
            while (i12 < 10) {
                if (this.f10405i == this.f10404g) {
                    J(1);
                }
                int i16 = this.f10405i;
                this.f10405i = i16 + 1;
                if (bArr[i16] < 0) {
                    i12++;
                }
            }
            throw InvalidProtocolBufferException.c();
            return true;
        }
    }

    public static a d(byte[] bArr, int i10, int i11, boolean z10) {
        a aVar = new a(bArr, i10, i11, z10);
        try {
            aVar.f(i11);
            return aVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract void a(int i10);

    public abstract int b();

    public abstract boolean c();

    public abstract void e(int i10);

    public abstract int f(int i10);

    public abstract boolean g();

    public abstract g.f h();

    public abstract double i();

    public abstract int j();

    public abstract int k();

    public abstract long l();

    public abstract float m();

    public abstract int n();

    public abstract long o();

    public abstract int p();

    public abstract long q();

    public abstract int r();

    public abstract long s();

    public abstract String t();

    public abstract String u();

    public abstract int v();

    public abstract int w();

    public abstract long x();

    public abstract boolean y(int i10);

    public final void z() {
        int v4;
        do {
            v4 = v();
            if (v4 == 0) {
                return;
            }
            int i10 = this.f10392a;
            if (i10 < this.f10393b) {
                this.f10392a = i10 + 1;
                this.f10392a--;
            } else {
                throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
        } while (y(v4));
    }
}
