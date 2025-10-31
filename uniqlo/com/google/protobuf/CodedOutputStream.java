package com.google.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.protobuf.m1;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class CodedOutputStream extends androidx.datastore.preferences.protobuf.f {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f10316c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f10317d = l1.f10435e;

    /* renamed from: b, reason: collision with root package name */
    public j f10318b;

    /* loaded from: classes2.dex */
    public static abstract class a extends CodedOutputStream {

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f10319e;

        /* renamed from: f, reason: collision with root package name */
        public final int f10320f;

        /* renamed from: i, reason: collision with root package name */
        public int f10321i;

        public a(int i10) {
            if (i10 >= 0) {
                byte[] bArr = new byte[Math.max(i10, 20)];
                this.f10319e = bArr;
                this.f10320f = bArr.length;
                return;
            }
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }

        public final void Y0(int i10) {
            int i11 = this.f10321i;
            int i12 = i11 + 1;
            byte[] bArr = this.f10319e;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f10321i = i14 + 1;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        }

        public final void Z0(long j10) {
            int i10 = this.f10321i;
            int i11 = i10 + 1;
            byte[] bArr = this.f10319e;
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
            this.f10321i = i17 + 1;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        }

        public final void a1(int i10, int i11) {
            b1((i10 << 3) | i11);
        }

        public final void b1(int i10) {
            boolean z10 = CodedOutputStream.f10317d;
            byte[] bArr = this.f10319e;
            if (z10) {
                while ((i10 & (-128)) != 0) {
                    int i11 = this.f10321i;
                    this.f10321i = i11 + 1;
                    l1.q(bArr, i11, (byte) ((i10 & ModuleDescriptor.MODULE_VERSION) | 128));
                    i10 >>>= 7;
                }
                int i12 = this.f10321i;
                this.f10321i = i12 + 1;
                l1.q(bArr, i12, (byte) i10);
                return;
            }
            while ((i10 & (-128)) != 0) {
                int i13 = this.f10321i;
                this.f10321i = i13 + 1;
                bArr[i13] = (byte) ((i10 & ModuleDescriptor.MODULE_VERSION) | 128);
                i10 >>>= 7;
            }
            int i14 = this.f10321i;
            this.f10321i = i14 + 1;
            bArr[i14] = (byte) i10;
        }

        public final void c1(long j10) {
            boolean z10 = CodedOutputStream.f10317d;
            byte[] bArr = this.f10319e;
            if (z10) {
                while ((j10 & (-128)) != 0) {
                    int i10 = this.f10321i;
                    this.f10321i = i10 + 1;
                    l1.q(bArr, i10, (byte) ((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128));
                    j10 >>>= 7;
                }
                int i11 = this.f10321i;
                this.f10321i = i11 + 1;
                l1.q(bArr, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                int i12 = this.f10321i;
                this.f10321i = i12 + 1;
                bArr[i12] = (byte) ((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128);
                j10 >>>= 7;
            }
            int i13 = this.f10321i;
            this.f10321i = i13 + 1;
            bArr[i13] = (byte) j10;
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends CodedOutputStream {

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f10322e;

        /* renamed from: f, reason: collision with root package name */
        public final int f10323f;

        /* renamed from: i, reason: collision with root package name */
        public int f10324i;

        public b(byte[] bArr, int i10, int i11) {
            if (bArr != null) {
                int i12 = i10 + i11;
                if ((i10 | i11 | (bArr.length - i12)) >= 0) {
                    this.f10322e = bArr;
                    this.f10324i = i10;
                    this.f10323f = i12;
                    return;
                }
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            throw new NullPointerException("buffer");
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void C0(byte b9) {
            try {
                byte[] bArr = this.f10322e;
                int i10 = this.f10324i;
                this.f10324i = i10 + 1;
                bArr[i10] = b9;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10324i), Integer.valueOf(this.f10323f), 1), e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void D0(int i10, boolean z10) {
            T0(i10, 0);
            C0(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void E0(byte[] bArr, int i10) {
            V0(i10);
            Z0(bArr, 0, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void F0(int i10, g gVar) {
            T0(i10, 2);
            G0(gVar);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void G0(g gVar) {
            V0(gVar.size());
            gVar.q(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void H0(int i10, int i11) {
            T0(i10, 5);
            I0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void I0(int i10) {
            try {
                byte[] bArr = this.f10322e;
                int i11 = this.f10324i;
                int i12 = i11 + 1;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i12 + 1;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i13 + 1;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f10324i = i14 + 1;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10324i), Integer.valueOf(this.f10323f), 1), e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void J0(int i10, long j10) {
            T0(i10, 1);
            K0(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void K0(long j10) {
            try {
                byte[] bArr = this.f10322e;
                int i10 = this.f10324i;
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
                this.f10324i = i17 + 1;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10324i), Integer.valueOf(this.f10323f), 1), e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void L0(int i10, int i11) {
            T0(i10, 0);
            M0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void M0(int i10) {
            if (i10 >= 0) {
                V0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void N0(int i10, n0 n0Var, c1 c1Var) {
            T0(i10, 2);
            V0(((com.google.protobuf.a) n0Var).q(c1Var));
            c1Var.g(n0Var, this.f10318b);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void O0(n0 n0Var) {
            V0(n0Var.f());
            n0Var.j(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void P0(int i10, n0 n0Var) {
            T0(1, 3);
            U0(2, i10);
            T0(3, 2);
            O0(n0Var);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Q0(int i10, g gVar) {
            T0(1, 3);
            U0(2, i10);
            F0(3, gVar);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void R0(int i10, String str) {
            T0(i10, 2);
            S0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void S0(String str) {
            int i10 = this.f10324i;
            try {
                int y02 = CodedOutputStream.y0(str.length() * 3);
                int y03 = CodedOutputStream.y0(str.length());
                int i11 = this.f10323f;
                byte[] bArr = this.f10322e;
                if (y03 == y02) {
                    int i12 = i10 + y03;
                    this.f10324i = i12;
                    int b9 = m1.f10444a.b(str, bArr, i12, i11 - i12);
                    this.f10324i = i10;
                    V0((b9 - i10) - y03);
                    this.f10324i = b9;
                } else {
                    V0(m1.b(str));
                    int i13 = this.f10324i;
                    this.f10324i = m1.f10444a.b(str, bArr, i13, i11 - i13);
                }
            } catch (m1.d e10) {
                this.f10324i = i10;
                B0(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void T0(int i10, int i11) {
            V0((i10 << 3) | i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void U0(int i10, int i11) {
            T0(i10, 0);
            V0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void V0(int i10) {
            while (true) {
                int i11 = i10 & (-128);
                byte[] bArr = this.f10322e;
                if (i11 == 0) {
                    int i12 = this.f10324i;
                    this.f10324i = i12 + 1;
                    bArr[i12] = (byte) i10;
                    return;
                } else {
                    try {
                        int i13 = this.f10324i;
                        this.f10324i = i13 + 1;
                        bArr[i13] = (byte) ((i10 & ModuleDescriptor.MODULE_VERSION) | 128);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10324i), Integer.valueOf(this.f10323f), 1), e10);
                    }
                }
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10324i), Integer.valueOf(this.f10323f), 1), e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void W0(int i10, long j10) {
            T0(i10, 0);
            X0(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void X0(long j10) {
            boolean z10 = CodedOutputStream.f10317d;
            int i10 = this.f10323f;
            byte[] bArr = this.f10322e;
            if (z10 && i10 - this.f10324i >= 10) {
                while ((j10 & (-128)) != 0) {
                    int i11 = this.f10324i;
                    this.f10324i = i11 + 1;
                    l1.q(bArr, i11, (byte) ((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128));
                    j10 >>>= 7;
                }
                int i12 = this.f10324i;
                this.f10324i = i12 + 1;
                l1.q(bArr, i12, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    int i13 = this.f10324i;
                    this.f10324i = i13 + 1;
                    bArr[i13] = (byte) ((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10324i), Integer.valueOf(i10), 1), e10);
                }
            }
            int i14 = this.f10324i;
            this.f10324i = i14 + 1;
            bArr[i14] = (byte) j10;
        }

        public final int Y0() {
            return this.f10323f - this.f10324i;
        }

        public final void Z0(byte[] bArr, int i10, int i11) {
            try {
                System.arraycopy(bArr, i10, this.f10322e, this.f10324i, i11);
                this.f10324i += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10324i), Integer.valueOf(this.f10323f), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void d0(byte[] bArr, int i10, int i11) {
            Z0(bArr, i10, i11);
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends a {

        /* renamed from: p, reason: collision with root package name */
        public final OutputStream f10325p;

        public c(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream != null) {
                this.f10325p = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void C0(byte b9) {
            if (this.f10321i == this.f10320f) {
                d1();
            }
            int i10 = this.f10321i;
            this.f10321i = i10 + 1;
            this.f10319e[i10] = b9;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void D0(int i10, boolean z10) {
            e1(11);
            a1(i10, 0);
            byte b9 = z10 ? (byte) 1 : (byte) 0;
            int i11 = this.f10321i;
            this.f10321i = i11 + 1;
            this.f10319e[i11] = b9;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void E0(byte[] bArr, int i10) {
            V0(i10);
            f1(bArr, 0, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void F0(int i10, g gVar) {
            T0(i10, 2);
            G0(gVar);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void G0(g gVar) {
            V0(gVar.size());
            gVar.q(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void H0(int i10, int i11) {
            e1(14);
            a1(i10, 5);
            Y0(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void I0(int i10) {
            e1(4);
            Y0(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void J0(int i10, long j10) {
            e1(18);
            a1(i10, 1);
            Z0(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void K0(long j10) {
            e1(8);
            Z0(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void L0(int i10, int i11) {
            e1(20);
            a1(i10, 0);
            if (i11 >= 0) {
                b1(i11);
            } else {
                c1(i11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void M0(int i10) {
            if (i10 >= 0) {
                V0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void N0(int i10, n0 n0Var, c1 c1Var) {
            T0(i10, 2);
            V0(((com.google.protobuf.a) n0Var).q(c1Var));
            c1Var.g(n0Var, this.f10318b);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void O0(n0 n0Var) {
            V0(n0Var.f());
            n0Var.j(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void P0(int i10, n0 n0Var) {
            T0(1, 3);
            U0(2, i10);
            T0(3, 2);
            O0(n0Var);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Q0(int i10, g gVar) {
            T0(1, 3);
            U0(2, i10);
            F0(3, gVar);
            T0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void R0(int i10, String str) {
            T0(i10, 2);
            S0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void S0(String str) {
            try {
                int length = str.length() * 3;
                int y02 = CodedOutputStream.y0(length);
                int i10 = y02 + length;
                int i11 = this.f10320f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int b9 = m1.f10444a.b(str, bArr, 0, length);
                    V0(b9);
                    f1(bArr, 0, b9);
                    return;
                }
                if (i10 > i11 - this.f10321i) {
                    d1();
                }
                int y03 = CodedOutputStream.y0(str.length());
                int i12 = this.f10321i;
                byte[] bArr2 = this.f10319e;
                try {
                    try {
                        if (y03 == y02) {
                            int i13 = i12 + y03;
                            this.f10321i = i13;
                            int b10 = m1.f10444a.b(str, bArr2, i13, i11 - i13);
                            this.f10321i = i12;
                            b1((b10 - i12) - y03);
                            this.f10321i = b10;
                        } else {
                            int b11 = m1.b(str);
                            b1(b11);
                            this.f10321i = m1.f10444a.b(str, bArr2, this.f10321i, b11);
                        }
                    } catch (m1.d e10) {
                        this.f10321i = i12;
                        throw e10;
                    }
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (m1.d e12) {
                B0(str, e12);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void T0(int i10, int i11) {
            V0((i10 << 3) | i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void U0(int i10, int i11) {
            e1(20);
            a1(i10, 0);
            b1(i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void V0(int i10) {
            e1(5);
            b1(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void W0(int i10, long j10) {
            e1(20);
            a1(i10, 0);
            c1(j10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void X0(long j10) {
            e1(10);
            c1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void d0(byte[] bArr, int i10, int i11) {
            f1(bArr, i10, i11);
        }

        public final void d1() {
            this.f10325p.write(this.f10319e, 0, this.f10321i);
            this.f10321i = 0;
        }

        public final void e1(int i10) {
            if (this.f10320f - this.f10321i < i10) {
                d1();
            }
        }

        public final void f1(byte[] bArr, int i10, int i11) {
            int i12 = this.f10321i;
            int i13 = this.f10320f;
            int i14 = i13 - i12;
            byte[] bArr2 = this.f10319e;
            if (i14 >= i11) {
                System.arraycopy(bArr, i10, bArr2, i12, i11);
                this.f10321i += i11;
                return;
            }
            System.arraycopy(bArr, i10, bArr2, i12, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f10321i = i13;
            d1();
            if (i16 <= i13) {
                System.arraycopy(bArr, i15, bArr2, 0, i16);
                this.f10321i = i16;
            } else {
                this.f10325p.write(bArr, i15, i16);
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

    public static int f0(int i10, g gVar) {
        int w02 = w0(i10);
        int size = gVar.size();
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
    public static int l0(int i10, n0 n0Var, c1 c1Var) {
        return ((com.google.protobuf.a) n0Var).q(c1Var) + (w0(i10) * 2);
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

    public static int p0(a0 a0Var) {
        int i10;
        if (a0Var.f10330b != null) {
            i10 = a0Var.f10330b.size();
        } else if (a0Var.f10329a != null) {
            i10 = a0Var.f10329a.f();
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
            length = m1.b(str);
        } catch (m1.d unused) {
            length = str.getBytes(w.f10490a).length;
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

    public final void B0(String str, m1.d dVar) {
        f10316c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(w.f10490a);
        try {
            V0(bytes.length);
            d0(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new OutOfSpaceException(e10);
        }
    }

    public abstract void C0(byte b9);

    public abstract void D0(int i10, boolean z10);

    public abstract void E0(byte[] bArr, int i10);

    public abstract void F0(int i10, g gVar);

    public abstract void G0(g gVar);

    public abstract void H0(int i10, int i11);

    public abstract void I0(int i10);

    public abstract void J0(int i10, long j10);

    public abstract void K0(long j10);

    public abstract void L0(int i10, int i11);

    public abstract void M0(int i10);

    public abstract void N0(int i10, n0 n0Var, c1 c1Var);

    public abstract void O0(n0 n0Var);

    public abstract void P0(int i10, n0 n0Var);

    public abstract void Q0(int i10, g gVar);

    public abstract void R0(int i10, String str);

    public abstract void S0(String str);

    public abstract void T0(int i10, int i11);

    public abstract void U0(int i10, int i11);

    public abstract void V0(int i10);

    public abstract void W0(int i10, long j10);

    public abstract void X0(long j10);

    /* loaded from: classes2.dex */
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
