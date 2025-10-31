package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.h;
import com.google.android.gms.common.api.a;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: CodedInputStream.java */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public int f3144a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3145b = 100;

    /* renamed from: c, reason: collision with root package name */
    public final int f3146c = a.e.API_PRIORITY_OTHER;

    /* renamed from: d, reason: collision with root package name */
    public j f3147d;

    /* compiled from: CodedInputStream.java */
    /* loaded from: classes.dex */
    public static final class a extends i {

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f3148e;

        /* renamed from: f, reason: collision with root package name */
        public int f3149f;

        /* renamed from: g, reason: collision with root package name */
        public int f3150g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public final int f3151i;

        /* renamed from: j, reason: collision with root package name */
        public int f3152j;

        /* renamed from: k, reason: collision with root package name */
        public int f3153k = a.e.API_PRIORITY_OTHER;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f3148e = bArr;
            this.f3149f = i11 + i10;
            this.h = i10;
            this.f3151i = i10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r3[r2] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int A() {
            int i10;
            int i11 = this.h;
            int i12 = this.f3149f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f3148e;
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
            return (int) C();
        }

        public final long B() {
            long j10;
            long j11;
            long j12;
            int i10;
            int i11 = this.h;
            int i12 = this.f3149f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f3148e;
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
            return C();
        }

        public final long C() {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.h;
                if (i11 != this.f3149f) {
                    this.h = i11 + 1;
                    j10 |= (r3 & Byte.MAX_VALUE) << i10;
                    if ((this.f3148e[i11] & 128) == 0) {
                        return j10;
                    }
                } else {
                    throw InvalidProtocolBufferException.f();
                }
            }
            throw InvalidProtocolBufferException.c();
        }

        public final void D(int i10) {
            if (i10 >= 0) {
                int i11 = this.f3149f;
                int i12 = this.h;
                if (i10 <= i11 - i12) {
                    this.h = i12 + i10;
                    return;
                }
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.d();
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final void a(int i10) {
            if (this.f3152j == i10) {
            } else {
                throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int b() {
            return this.h - this.f3151i;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final boolean c() {
            if (this.h == this.f3149f) {
                return true;
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final void d(int i10) {
            this.f3153k = i10;
            int i11 = this.f3149f + this.f3150g;
            this.f3149f = i11;
            int i12 = i11 - this.f3151i;
            if (i12 > i10) {
                int i13 = i12 - i10;
                this.f3150g = i13;
                this.f3149f = i11 - i13;
                return;
            }
            this.f3150g = 0;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int e(int i10) {
            if (i10 >= 0) {
                int i11 = this.h;
                int i12 = this.f3151i;
                int i13 = (i11 - i12) + i10;
                int i14 = this.f3153k;
                if (i13 <= i14) {
                    this.f3153k = i13;
                    int i15 = this.f3149f + this.f3150g;
                    this.f3149f = i15;
                    int i16 = i15 - i12;
                    if (i16 > i13) {
                        int i17 = i16 - i13;
                        this.f3150g = i17;
                        this.f3149f = i15 - i17;
                    } else {
                        this.f3150g = 0;
                    }
                    return i14;
                }
                throw InvalidProtocolBufferException.f();
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final boolean f() {
            if (B() != 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final h.e g() {
            byte[] bArr;
            int A = A();
            byte[] bArr2 = this.f3148e;
            if (A > 0) {
                int i10 = this.f3149f;
                int i11 = this.h;
                if (A <= i10 - i11) {
                    h.e i12 = h.i(bArr2, i11, A);
                    this.h += A;
                    return i12;
                }
            }
            if (A == 0) {
                return h.f3133b;
            }
            if (A > 0) {
                int i13 = this.f3149f;
                int i14 = this.h;
                if (A <= i13 - i14) {
                    int i15 = A + i14;
                    this.h = i15;
                    bArr = Arrays.copyOfRange(bArr2, i14, i15);
                    h.e eVar = h.f3133b;
                    return new h.e(bArr);
                }
            }
            if (A <= 0) {
                if (A == 0) {
                    bArr = y.f3242b;
                    h.e eVar2 = h.f3133b;
                    return new h.e(bArr);
                }
                throw InvalidProtocolBufferException.d();
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final double h() {
            return Double.longBitsToDouble(z());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int i() {
            return A();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int j() {
            return y();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long k() {
            return z();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final float l() {
            return Float.intBitsToFloat(y());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int m() {
            return A();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long n() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int o() {
            return y();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long p() {
            return z();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int q() {
            int A = A();
            return (-(A & 1)) ^ (A >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long r() {
            long B = B();
            return (-(B & 1)) ^ (B >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final String s() {
            int A = A();
            if (A > 0) {
                int i10 = this.f3149f;
                int i11 = this.h;
                if (A <= i10 - i11) {
                    String str = new String(this.f3148e, i11, A, y.f3241a);
                    this.h += A;
                    return str;
                }
            }
            if (A == 0) {
                return "";
            }
            if (A < 0) {
                throw InvalidProtocolBufferException.d();
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final String t() {
            int A = A();
            if (A > 0) {
                int i10 = this.f3149f;
                int i11 = this.h;
                if (A <= i10 - i11) {
                    String a10 = n1.f3191a.a(this.f3148e, i11, A);
                    this.h += A;
                    return a10;
                }
            }
            if (A == 0) {
                return "";
            }
            if (A <= 0) {
                throw InvalidProtocolBufferException.d();
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int u() {
            if (c()) {
                this.f3152j = 0;
                return 0;
            }
            int A = A();
            this.f3152j = A;
            if ((A >>> 3) != 0) {
                return A;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int v() {
            return A();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long w() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final boolean x(int i10) {
            int u;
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
                                D(4);
                                return true;
                            }
                            int i13 = InvalidProtocolBufferException.f3077a;
                            throw new InvalidProtocolBufferException.InvalidWireTypeException();
                        }
                        do {
                            u = u();
                            if (u == 0) {
                                break;
                            }
                        } while (x(u));
                        a(((i10 >>> 3) << 3) | 4);
                        return true;
                    }
                    D(A());
                    return true;
                }
                D(8);
                return true;
            }
            int i14 = this.f3149f - this.h;
            byte[] bArr = this.f3148e;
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
                if (i16 != this.f3149f) {
                    this.h = i16 + 1;
                    if (bArr[i16] < 0) {
                        i12++;
                    }
                } else {
                    throw InvalidProtocolBufferException.f();
                }
            }
            throw InvalidProtocolBufferException.c();
            return true;
        }

        public final int y() {
            int i10 = this.h;
            if (this.f3149f - i10 >= 4) {
                this.h = i10 + 4;
                byte[] bArr = this.f3148e;
                return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
            }
            throw InvalidProtocolBufferException.f();
        }

        public final long z() {
            int i10 = this.h;
            if (this.f3149f - i10 >= 8) {
                this.h = i10 + 8;
                byte[] bArr = this.f3148e;
                return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
            }
            throw InvalidProtocolBufferException.f();
        }
    }

    /* compiled from: CodedInputStream.java */
    /* loaded from: classes.dex */
    public static final class b extends i {

        /* renamed from: e, reason: collision with root package name */
        public final InputStream f3154e;

        /* renamed from: f, reason: collision with root package name */
        public final byte[] f3155f;

        /* renamed from: g, reason: collision with root package name */
        public int f3156g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f3157i;

        /* renamed from: j, reason: collision with root package name */
        public int f3158j;

        /* renamed from: k, reason: collision with root package name */
        public int f3159k;

        /* renamed from: l, reason: collision with root package name */
        public int f3160l = a.e.API_PRIORITY_OTHER;

        public b(FileInputStream fileInputStream) {
            Charset charset = y.f3241a;
            this.f3154e = fileInputStream;
            this.f3155f = new byte[4096];
            this.f3156g = 0;
            this.f3157i = 0;
            this.f3159k = 0;
        }

        public final ArrayList A(int i10) {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int min = Math.min(i10, 4096);
                byte[] bArr = new byte[min];
                int i11 = 0;
                while (i11 < min) {
                    int read = this.f3154e.read(bArr, i11, min - i11);
                    if (read != -1) {
                        this.f3159k += read;
                        i11 += read;
                    } else {
                        throw InvalidProtocolBufferException.f();
                    }
                }
                i10 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int B() {
            int i10 = this.f3157i;
            if (this.f3156g - i10 < 4) {
                H(4);
                i10 = this.f3157i;
            }
            this.f3157i = i10 + 4;
            byte[] bArr = this.f3155f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long C() {
            int i10 = this.f3157i;
            if (this.f3156g - i10 < 8) {
                H(8);
                i10 = this.f3157i;
            }
            this.f3157i = i10 + 8;
            byte[] bArr = this.f3155f;
            return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r3[r2] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int D() {
            int i10;
            int i11 = this.f3157i;
            int i12 = this.f3156g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f3155f;
                byte b9 = bArr[i11];
                if (b9 >= 0) {
                    this.f3157i = i13;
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
                    this.f3157i = i14;
                    return i10;
                }
            }
            return (int) F();
        }

        public final long E() {
            long j10;
            long j11;
            long j12;
            int i10;
            int i11 = this.f3157i;
            int i12 = this.f3156g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f3155f;
                byte b9 = bArr[i11];
                if (b9 >= 0) {
                    this.f3157i = i13;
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
                                this.f3157i = i14;
                                return j11;
                            }
                        }
                        i14 = i16;
                        j11 = j10;
                        this.f3157i = i14;
                        return j11;
                    }
                    j11 = i10;
                    this.f3157i = i14;
                    return j11;
                }
            }
            return F();
        }

        public final long F() {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f3157i == this.f3156g) {
                    H(1);
                }
                int i11 = this.f3157i;
                this.f3157i = i11 + 1;
                j10 |= (r3 & Byte.MAX_VALUE) << i10;
                if ((this.f3155f[i11] & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.c();
        }

        public final void G() {
            int i10 = this.f3156g + this.h;
            this.f3156g = i10;
            int i11 = this.f3159k + i10;
            int i12 = this.f3160l;
            if (i11 > i12) {
                int i13 = i11 - i12;
                this.h = i13;
                this.f3156g = i10 - i13;
                return;
            }
            this.h = 0;
        }

        public final void H(int i10) {
            if (!J(i10)) {
                if (i10 > (this.f3146c - this.f3159k) - this.f3157i) {
                    throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                throw InvalidProtocolBufferException.f();
            }
        }

        public final void I(int i10) {
            int i11 = this.f3156g;
            int i12 = this.f3157i;
            if (i10 <= i11 - i12 && i10 >= 0) {
                this.f3157i = i12 + i10;
                return;
            }
            InputStream inputStream = this.f3154e;
            if (i10 >= 0) {
                int i13 = this.f3159k;
                int i14 = i13 + i12;
                int i15 = i14 + i10;
                int i16 = this.f3160l;
                if (i15 <= i16) {
                    this.f3159k = i14;
                    int i17 = i11 - i12;
                    this.f3156g = 0;
                    this.f3157i = 0;
                    while (i17 < i10) {
                        long j10 = i10 - i17;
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
                        } finally {
                            this.f3159k += i17;
                            G();
                        }
                    }
                    if (i17 < i10) {
                        int i18 = this.f3156g;
                        int i19 = i18 - this.f3157i;
                        this.f3157i = i18;
                        H(1);
                        while (true) {
                            int i20 = i10 - i19;
                            int i21 = this.f3156g;
                            if (i20 > i21) {
                                i19 += i21;
                                this.f3157i = i21;
                                H(1);
                            } else {
                                this.f3157i = i20;
                                return;
                            }
                        }
                    }
                } else {
                    I((i16 - i13) - i12);
                    throw InvalidProtocolBufferException.f();
                }
            } else {
                throw InvalidProtocolBufferException.d();
            }
        }

        public final boolean J(int i10) {
            int i11 = this.f3157i;
            int i12 = i11 + i10;
            int i13 = this.f3156g;
            if (i12 > i13) {
                int i14 = this.f3159k;
                int i15 = this.f3146c;
                if (i10 > (i15 - i14) - i11 || i14 + i11 + i10 > this.f3160l) {
                    return false;
                }
                byte[] bArr = this.f3155f;
                if (i11 > 0) {
                    if (i13 > i11) {
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.f3159k += i11;
                    this.f3156g -= i11;
                    this.f3157i = 0;
                }
                int i16 = this.f3156g;
                int min = Math.min(bArr.length - i16, (i15 - this.f3159k) - i16);
                InputStream inputStream = this.f3154e;
                int read = inputStream.read(bArr, i16, min);
                if (read != 0 && read >= -1 && read <= bArr.length) {
                    if (read <= 0) {
                        return false;
                    }
                    this.f3156g += read;
                    G();
                    if (this.f3156g >= i10) {
                        return true;
                    }
                    return J(i10);
                }
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            }
            throw new IllegalStateException(androidx.activity.b.c("refillBuffer() called when ", i10, " bytes were already available in buffer"));
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final void a(int i10) {
            if (this.f3158j == i10) {
            } else {
                throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int b() {
            return this.f3159k + this.f3157i;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final boolean c() {
            if (this.f3157i == this.f3156g && !J(1)) {
                return true;
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final void d(int i10) {
            this.f3160l = i10;
            G();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int e(int i10) {
            if (i10 >= 0) {
                int i11 = this.f3159k + this.f3157i + i10;
                int i12 = this.f3160l;
                if (i11 <= i12) {
                    this.f3160l = i11;
                    G();
                    return i12;
                }
                throw InvalidProtocolBufferException.f();
            }
            throw InvalidProtocolBufferException.d();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final boolean f() {
            if (E() != 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final h.e g() {
            int D = D();
            int i10 = this.f3156g;
            int i11 = this.f3157i;
            int i12 = i10 - i11;
            byte[] bArr = this.f3155f;
            if (D <= i12 && D > 0) {
                h.e i13 = h.i(bArr, i11, D);
                this.f3157i += D;
                return i13;
            }
            if (D == 0) {
                return h.f3133b;
            }
            byte[] z10 = z(D);
            if (z10 != null) {
                return h.i(z10, 0, z10.length);
            }
            int i14 = this.f3157i;
            int i15 = this.f3156g;
            int i16 = i15 - i14;
            this.f3159k += i15;
            this.f3157i = 0;
            this.f3156g = 0;
            ArrayList A = A(D - i16);
            byte[] bArr2 = new byte[D];
            System.arraycopy(bArr, i14, bArr2, 0, i16);
            Iterator it = A.iterator();
            while (it.hasNext()) {
                byte[] bArr3 = (byte[]) it.next();
                System.arraycopy(bArr3, 0, bArr2, i16, bArr3.length);
                i16 += bArr3.length;
            }
            h.e eVar = h.f3133b;
            return new h.e(bArr2);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final double h() {
            return Double.longBitsToDouble(C());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int i() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int j() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long k() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final float l() {
            return Float.intBitsToFloat(B());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int m() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long n() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int o() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long p() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int q() {
            int D = D();
            return (-(D & 1)) ^ (D >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long r() {
            long E = E();
            return (-(E & 1)) ^ (E >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final String s() {
            int D = D();
            byte[] bArr = this.f3155f;
            if (D > 0) {
                int i10 = this.f3156g;
                int i11 = this.f3157i;
                if (D <= i10 - i11) {
                    String str = new String(bArr, i11, D, y.f3241a);
                    this.f3157i += D;
                    return str;
                }
            }
            if (D == 0) {
                return "";
            }
            if (D <= this.f3156g) {
                H(D);
                String str2 = new String(bArr, this.f3157i, D, y.f3241a);
                this.f3157i += D;
                return str2;
            }
            return new String(y(D), y.f3241a);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final String t() {
            int D = D();
            int i10 = this.f3157i;
            int i11 = this.f3156g;
            int i12 = i11 - i10;
            byte[] bArr = this.f3155f;
            if (D <= i12 && D > 0) {
                this.f3157i = i10 + D;
            } else {
                if (D == 0) {
                    return "";
                }
                i10 = 0;
                if (D <= i11) {
                    H(D);
                    this.f3157i = D + 0;
                } else {
                    bArr = y(D);
                }
            }
            return n1.f3191a.a(bArr, i10, D);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int u() {
            if (c()) {
                this.f3158j = 0;
                return 0;
            }
            int D = D();
            this.f3158j = D;
            if ((D >>> 3) != 0) {
                return D;
            }
            throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final int v() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final long w() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public final boolean x(int i10) {
            int u;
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
                                I(4);
                                return true;
                            }
                            int i13 = InvalidProtocolBufferException.f3077a;
                            throw new InvalidProtocolBufferException.InvalidWireTypeException();
                        }
                        do {
                            u = u();
                            if (u == 0) {
                                break;
                            }
                        } while (x(u));
                        a(((i10 >>> 3) << 3) | 4);
                        return true;
                    }
                    I(D());
                    return true;
                }
                I(8);
                return true;
            }
            int i14 = this.f3156g - this.f3157i;
            byte[] bArr = this.f3155f;
            if (i14 >= 10) {
                while (i12 < 10) {
                    int i15 = this.f3157i;
                    this.f3157i = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw InvalidProtocolBufferException.c();
            }
            while (i12 < 10) {
                if (this.f3157i == this.f3156g) {
                    H(1);
                }
                int i16 = this.f3157i;
                this.f3157i = i16 + 1;
                if (bArr[i16] < 0) {
                    i12++;
                }
            }
            throw InvalidProtocolBufferException.c();
            return true;
        }

        public final byte[] y(int i10) {
            byte[] z10 = z(i10);
            if (z10 != null) {
                return z10;
            }
            int i11 = this.f3157i;
            int i12 = this.f3156g;
            int i13 = i12 - i11;
            this.f3159k += i12;
            this.f3157i = 0;
            this.f3156g = 0;
            ArrayList A = A(i10 - i13);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f3155f, i11, bArr, 0, i13);
            Iterator it = A.iterator();
            while (it.hasNext()) {
                byte[] bArr2 = (byte[]) it.next();
                System.arraycopy(bArr2, 0, bArr, i13, bArr2.length);
                i13 += bArr2.length;
            }
            return bArr;
        }

        public final byte[] z(int i10) {
            if (i10 == 0) {
                return y.f3242b;
            }
            if (i10 >= 0) {
                int i11 = this.f3159k;
                int i12 = this.f3157i;
                int i13 = i11 + i12 + i10;
                if (i13 - this.f3146c <= 0) {
                    int i14 = this.f3160l;
                    if (i13 <= i14) {
                        int i15 = this.f3156g - i12;
                        int i16 = i10 - i15;
                        InputStream inputStream = this.f3154e;
                        if (i16 >= 4096 && i16 > inputStream.available()) {
                            return null;
                        }
                        byte[] bArr = new byte[i10];
                        System.arraycopy(this.f3155f, this.f3157i, bArr, 0, i15);
                        this.f3159k += this.f3156g;
                        this.f3157i = 0;
                        this.f3156g = 0;
                        while (i15 < i10) {
                            int read = inputStream.read(bArr, i15, i10 - i15);
                            if (read != -1) {
                                this.f3159k += read;
                                i15 += read;
                            } else {
                                throw InvalidProtocolBufferException.f();
                            }
                        }
                        return bArr;
                    }
                    I((i14 - i11) - i12);
                    throw InvalidProtocolBufferException.f();
                }
                throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw InvalidProtocolBufferException.d();
        }
    }

    public abstract void a(int i10);

    public abstract int b();

    public abstract boolean c();

    public abstract void d(int i10);

    public abstract int e(int i10);

    public abstract boolean f();

    public abstract h.e g();

    public abstract double h();

    public abstract int i();

    public abstract int j();

    public abstract long k();

    public abstract float l();

    public abstract int m();

    public abstract long n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract String s();

    public abstract String t();

    public abstract int u();

    public abstract int v();

    public abstract long w();

    public abstract boolean x(int i10);
}
