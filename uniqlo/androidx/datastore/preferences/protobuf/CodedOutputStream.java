package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.n1;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import j1.p;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class CodedOutputStream extends f {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f3067c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f3068d = m1.f3187f;

    /* renamed from: b, reason: collision with root package name */
    public k f3069b;

    /* loaded from: classes.dex */
    public static abstract class a extends CodedOutputStream {

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f3070e;

        /* renamed from: f, reason: collision with root package name */
        public final int f3071f;

        /* renamed from: i, reason: collision with root package name */
        public int f3072i;

        public a(int i10) {
            if (i10 >= 0) {
                byte[] bArr = new byte[Math.max(i10, 20)];
                this.f3070e = bArr;
                this.f3071f = bArr.length;
                return;
            }
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }

        public final void Y0(int i10) {
            int i11 = this.f3072i;
            int i12 = i11 + 1;
            byte[] bArr = this.f3070e;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f3072i = i14 + 1;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        }

        public final void Z0(long j10) {
            int i10 = this.f3072i;
            int i11 = i10 + 1;
            byte[] bArr = this.f3070e;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i11 + 1;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i14 + 1;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i15 + 1;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i16 + 1;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f3072i = i17 + 1;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        }

        public final void a1(int i10, int i11) {
            b1((i10 << 3) | i11);
        }

        public final void b1(int i10) {
            boolean z10 = CodedOutputStream.f3068d;
            byte[] bArr = this.f3070e;
            if (z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f3072i;
                    this.f3072i = i11 + 1;
                    m1.p(bArr, i11, (byte) ((i10 & ModuleDescriptor.MODULE_VERSION) | 128));
                    i10 >>>= 7;
                }
                int i12 = this.f3072i;
                this.f3072i = i12 + 1;
                m1.p(bArr, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f3072i;
                this.f3072i = i13 + 1;
                bArr[i13] = (byte) ((i10 & ModuleDescriptor.MODULE_VERSION) | 128);
                i10 >>>= 7;
            }
            int i14 = this.f3072i;
            this.f3072i = i14 + 1;
            bArr[i14] = (byte) i10;
        }

        public final void c1(long j10) {
            boolean z10 = CodedOutputStream.f3068d;
            byte[] bArr = this.f3070e;
            if (z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f3072i;
                    this.f3072i = i10 + 1;
                    m1.p(bArr, i10, (byte) ((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128));
                    j10 >>>= 7;
                }
                int i11 = this.f3072i;
                this.f3072i = i11 + 1;
                m1.p(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f3072i;
                this.f3072i = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128);
                j10 >>>= 7;
            }
            int i13 = this.f3072i;
            this.f3072i = i13 + 1;
            bArr[i13] = (byte) j10;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends CodedOutputStream {

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f3073e;

        /* renamed from: f, reason: collision with root package name */
        public final int f3074f;

        /* renamed from: i, reason: collision with root package name */
        public int f3075i;

        public b(byte[] bArr, int i10) {
            int i11 = 0 + i10;
            if ((0 | i10 | (bArr.length - i11)) >= 0) {
                this.f3073e = bArr;
                this.f3075i = 0;
                this.f3074f = i11;
                return;
            }
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void C0(byte b9) {
            try {
                byte[] bArr = this.f3073e;
                int i10 = this.f3075i;
                this.f3075i = i10 + 1;
                bArr[i10] = b9;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3075i), Integer.valueOf(this.f3074f), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void D0(int i10, boolean z10) {
            T0(i10, 0);
            C0(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void E0(byte[] bArr, int i10) {
            V0(i10);
            Y0(bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void F0(int i10, h hVar) {
            T0(i10, 2);
            G0(hVar);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void G0(h hVar) {
            V0(hVar.size());
            hVar.p(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void H0(int i10, int i11) {
            T0(i10, 5);
            I0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void I0(int i10) {
            try {
                byte[] bArr = this.f3073e;
                int i11 = this.f3075i;
                int i12 = i11 + 1;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i12 + 1;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i13 + 1;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f3075i = i14 + 1;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3075i), Integer.valueOf(this.f3074f), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void J0(int i10, long j10) {
            T0(i10, 1);
            K0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void K0(long j10) {
            try {
                byte[] bArr = this.f3073e;
                int i10 = this.f3075i;
                int i11 = i10 + 1;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i11 + 1;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i12 + 1;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i13 + 1;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i14 + 1;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i15 + 1;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i16 + 1;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f3075i = i17 + 1;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3075i), Integer.valueOf(this.f3074f), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void L0(int i10, int i11) {
            T0(i10, 0);
            M0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void M0(int i10) {
            if (i10 >= 0) {
                V0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void N0(int i10, o0 o0Var, d1 d1Var) {
            T0(i10, 2);
            V0(((androidx.datastore.preferences.protobuf.a) o0Var).h(d1Var));
            d1Var.h(o0Var, this.f3069b);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void O0(o0 o0Var) {
            V0(o0Var.f());
            o0Var.i(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void P0(int i10, o0 o0Var) {
            T0(1, 3);
            U0(2, i10);
            T0(3, 2);
            O0(o0Var);
            T0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void Q0(int i10, h hVar) {
            T0(1, 3);
            U0(2, i10);
            F0(3, hVar);
            T0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void R0(int i10, String str) {
            T0(i10, 2);
            S0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void S0(String str) {
            int i10 = this.f3075i;
            try {
                int y02 = CodedOutputStream.y0(str.length() * 3);
                int y03 = CodedOutputStream.y0(str.length());
                int i11 = this.f3074f;
                byte[] bArr = this.f3073e;
                if (y03 == y02) {
                    int i12 = i10 + y03;
                    this.f3075i = i12;
                    int b9 = n1.f3191a.b(str, bArr, i12, i11 - i12);
                    this.f3075i = i10;
                    V0((b9 - i10) - y03);
                    this.f3075i = b9;
                } else {
                    V0(n1.b(str));
                    int i13 = this.f3075i;
                    this.f3075i = n1.f3191a.b(str, bArr, i13, i11 - i13);
                }
            } catch (n1.d e10) {
                this.f3075i = i10;
                B0(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void T0(int i10, int i11) {
            V0((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void U0(int i10, int i11) {
            T0(i10, 0);
            V0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void V0(int i10) {
            boolean z10 = CodedOutputStream.f3068d;
            int i11 = this.f3074f;
            byte[] bArr = this.f3073e;
            if (z10 && !d.a()) {
                int i12 = this.f3075i;
                if (i11 - i12 >= 5) {
                    if ((i10 & (-128)) == 0) {
                        this.f3075i = i12 + 1;
                        m1.p(bArr, i12, (byte) i10);
                        return;
                    }
                    this.f3075i = i12 + 1;
                    m1.p(bArr, i12, (byte) (i10 | 128));
                    int i13 = i10 >>> 7;
                    if ((i13 & (-128)) == 0) {
                        int i14 = this.f3075i;
                        this.f3075i = i14 + 1;
                        m1.p(bArr, i14, (byte) i13);
                        return;
                    }
                    int i15 = this.f3075i;
                    this.f3075i = i15 + 1;
                    m1.p(bArr, i15, (byte) (i13 | 128));
                    int i16 = i13 >>> 7;
                    if ((i16 & (-128)) == 0) {
                        int i17 = this.f3075i;
                        this.f3075i = i17 + 1;
                        m1.p(bArr, i17, (byte) i16);
                        return;
                    }
                    int i18 = this.f3075i;
                    this.f3075i = i18 + 1;
                    m1.p(bArr, i18, (byte) (i16 | 128));
                    int i19 = i16 >>> 7;
                    if ((i19 & (-128)) == 0) {
                        int i20 = this.f3075i;
                        this.f3075i = i20 + 1;
                        m1.p(bArr, i20, (byte) i19);
                        return;
                    } else {
                        int i21 = this.f3075i;
                        this.f3075i = i21 + 1;
                        m1.p(bArr, i21, (byte) (i19 | 128));
                        int i22 = this.f3075i;
                        this.f3075i = i22 + 1;
                        m1.p(bArr, i22, (byte) (i19 >>> 7));
                        return;
                    }
                }
            }
            while ((i10 & (-128)) != 0) {
                try {
                    int i23 = this.f3075i;
                    this.f3075i = i23 + 1;
                    bArr[i23] = (byte) ((i10 & ModuleDescriptor.MODULE_VERSION) | 128);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3075i), Integer.valueOf(i11), 1), e10);
                }
            }
            int i24 = this.f3075i;
            this.f3075i = i24 + 1;
            bArr[i24] = (byte) i10;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void W0(int i10, long j10) {
            T0(i10, 0);
            X0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void X0(long j10) {
            boolean z10 = CodedOutputStream.f3068d;
            int i10 = this.f3074f;
            byte[] bArr = this.f3073e;
            if (z10 && i10 - this.f3075i >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i11 = this.f3075i;
                    this.f3075i = i11 + 1;
                    m1.p(bArr, i11, (byte) ((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128));
                    j10 >>>= 7;
                }
                int i12 = this.f3075i;
                this.f3075i = i12 + 1;
                m1.p(bArr, i12, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i13 = this.f3075i;
                    this.f3075i = i13 + 1;
                    bArr[i13] = (byte) ((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3075i), Integer.valueOf(i10), 1), e10);
                }
            }
            int i14 = this.f3075i;
            this.f3075i = i14 + 1;
            bArr[i14] = (byte) j10;
        }

        public final void Y0(byte[] bArr, int i10, int i11) {
            try {
                System.arraycopy(bArr, i10, this.f3073e, this.f3075i, i11);
                this.f3075i += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f3075i), Integer.valueOf(this.f3074f), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void d0(byte[] bArr, int i10, int i11) {
            Y0(bArr, i10, i11);
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends a {

        /* renamed from: p, reason: collision with root package name */
        public final OutputStream f3076p;

        public c(p.b bVar, int i10) {
            super(i10);
            this.f3076p = bVar;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void C0(byte b9) {
            if (this.f3072i == this.f3071f) {
                d1();
            }
            int i10 = this.f3072i;
            this.f3072i = i10 + 1;
            this.f3070e[i10] = b9;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void D0(int i10, boolean z10) {
            e1(11);
            a1(i10, 0);
            byte b9 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f3072i;
            this.f3072i = i11 + 1;
            this.f3070e[i11] = b9;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void E0(byte[] bArr, int i10) {
            V0(i10);
            f1(bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void F0(int i10, h hVar) {
            T0(i10, 2);
            G0(hVar);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void G0(h hVar) {
            V0(hVar.size());
            hVar.p(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void H0(int i10, int i11) {
            e1(14);
            a1(i10, 5);
            Y0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void I0(int i10) {
            e1(4);
            Y0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void J0(int i10, long j10) {
            e1(18);
            a1(i10, 1);
            Z0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void K0(long j10) {
            e1(8);
            Z0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void L0(int i10, int i11) {
            e1(20);
            a1(i10, 0);
            if (i11 >= 0) {
                b1(i11);
            } else {
                c1(i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void M0(int i10) {
            if (i10 >= 0) {
                V0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void N0(int i10, o0 o0Var, d1 d1Var) {
            T0(i10, 2);
            V0(((androidx.datastore.preferences.protobuf.a) o0Var).h(d1Var));
            d1Var.h(o0Var, this.f3069b);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void O0(o0 o0Var) {
            V0(o0Var.f());
            o0Var.i(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void P0(int i10, o0 o0Var) {
            T0(1, 3);
            U0(2, i10);
            T0(3, 2);
            O0(o0Var);
            T0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void Q0(int i10, h hVar) {
            T0(1, 3);
            U0(2, i10);
            F0(3, hVar);
            T0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void R0(int i10, String str) {
            T0(i10, 2);
            S0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void S0(String str) {
            try {
                int length = str.length() * 3;
                int y02 = CodedOutputStream.y0(length);
                int i10 = y02 + length;
                int i11 = this.f3071f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int b9 = n1.f3191a.b(str, bArr, 0, length);
                    V0(b9);
                    f1(bArr, 0, b9);
                    return;
                }
                if (i10 > i11 - this.f3072i) {
                    d1();
                }
                int y03 = CodedOutputStream.y0(str.length());
                int i12 = this.f3072i;
                byte[] bArr2 = this.f3070e;
                try {
                    try {
                        if (y03 == y02) {
                            int i13 = i12 + y03;
                            this.f3072i = i13;
                            int b10 = n1.f3191a.b(str, bArr2, i13, i11 - i13);
                            this.f3072i = i12;
                            b1((b10 - i12) - y03);
                            this.f3072i = b10;
                        } else {
                            int b11 = n1.b(str);
                            b1(b11);
                            this.f3072i = n1.f3191a.b(str, bArr2, this.f3072i, b11);
                        }
                    } catch (n1.d e10) {
                        this.f3072i = i12;
                        throw e10;
                    }
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (n1.d e12) {
                B0(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void T0(int i10, int i11) {
            V0((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void U0(int i10, int i11) {
            e1(20);
            a1(i10, 0);
            b1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void V0(int i10) {
            e1(5);
            b1(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void W0(int i10, long j10) {
            e1(20);
            a1(i10, 0);
            c1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void X0(long j10) {
            e1(10);
            c1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void d0(byte[] bArr, int i10, int i11) {
            f1(bArr, i10, i11);
        }

        public final void d1() {
            this.f3076p.write(this.f3070e, 0, this.f3072i);
            this.f3072i = 0;
        }

        public final void e1(int i10) {
            if (this.f3071f - this.f3072i < i10) {
                d1();
            }
        }

        public final void f1(byte[] bArr, int i10, int i11) {
            int i12 = this.f3072i;
            int i13 = this.f3071f;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f3070e;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f3072i += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f3072i = i13;
            d1();
            if (i16 <= i13) {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f3072i = i16;
            } else {
                this.f3076p.write(bArr, i15, i16);
            }
        }
    }

    public static int A0(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        if ((j10 & (-16384)) != 0) {
            return i10 + 1;
        }
        return i10;
    }

    public static int e0(int i10) {
        return w0(i10) + 1;
    }

    public static int f0(int i10, h hVar) {
        int w02 = w0(i10);
        int size = hVar.size();
        return y0(size) + size + w02;
    }

    public static int g0(int i10) {
        return w0(i10) + 8;
    }

    public static int h0(int i10, int i11) {
        return n0(i11) + w0(i10);
    }

    public static int i0(int i10) {
        return w0(i10) + 4;
    }

    public static int j0(int i10) {
        return w0(i10) + 8;
    }

    public static int k0(int i10) {
        return w0(i10) + 4;
    }

    @Deprecated
    public static int l0(int i10, o0 o0Var, d1 d1Var) {
        return ((androidx.datastore.preferences.protobuf.a) o0Var).h(d1Var) + (w0(i10) * 2);
    }

    public static int m0(int i10, int i11) {
        return n0(i11) + w0(i10);
    }

    public static int n0(int i10) {
        if (i10 >= 0) {
            return y0(i10);
        }
        return 10;
    }

    public static int o0(int i10, long j10) {
        return A0(j10) + w0(i10);
    }

    public static int p0(b0 b0Var) {
        int i10;
        if (b0Var.f3084b != null) {
            i10 = b0Var.f3084b.size();
        } else if (b0Var.f3083a != null) {
            i10 = b0Var.f3083a.f();
        } else {
            i10 = 0;
        }
        return y0(i10) + i10;
    }

    public static int q0(int i10) {
        return w0(i10) + 4;
    }

    public static int r0(int i10) {
        return w0(i10) + 8;
    }

    public static int s0(int i10, int i11) {
        return y0((i11 >> 31) ^ (i11 << 1)) + w0(i10);
    }

    public static int t0(int i10, long j10) {
        return A0((j10 >> 63) ^ (j10 << 1)) + w0(i10);
    }

    public static int u0(int i10, String str) {
        return v0(str) + w0(i10);
    }

    public static int v0(String str) {
        int length;
        try {
            length = n1.b(str);
        } catch (n1.d unused) {
            length = str.getBytes(y.f3241a).length;
        }
        return y0(length) + length;
    }

    public static int w0(int i10) {
        return y0((i10 << 3) | 0);
    }

    public static int x0(int i10, int i11) {
        return y0(i11) + w0(i10);
    }

    public static int y0(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        if ((i10 & (-268435456)) == 0) {
            return 4;
        }
        return 5;
    }

    public static int z0(int i10, long j10) {
        return A0(j10) + w0(i10);
    }

    public final void B0(String str, n1.d dVar) {
        f3067c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(y.f3241a);
        try {
            V0(bytes.length);
            d0(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new OutOfSpaceException(e11);
        }
    }

    public abstract void C0(byte b9);

    public abstract void D0(int i10, boolean z10);

    public abstract void E0(byte[] bArr, int i10);

    public abstract void F0(int i10, h hVar);

    public abstract void G0(h hVar);

    public abstract void H0(int i10, int i11);

    public abstract void I0(int i10);

    public abstract void J0(int i10, long j10);

    public abstract void K0(long j10);

    public abstract void L0(int i10, int i11);

    public abstract void M0(int i10);

    public abstract void N0(int i10, o0 o0Var, d1 d1Var);

    public abstract void O0(o0 o0Var);

    public abstract void P0(int i10, o0 o0Var);

    public abstract void Q0(int i10, h hVar);

    public abstract void R0(int i10, String str);

    public abstract void S0(String str);

    public abstract void T0(int i10, int i11);

    public abstract void U0(int i10, int i11);

    public abstract void V0(int i10);

    public abstract void W0(int i10, long j10);

    public abstract void X0(long j10);

    /* loaded from: classes.dex */
    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
            super(a0.a.k("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), indexOutOfBoundsException);
        }

        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public OutOfSpaceException(IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
        }
    }
}
