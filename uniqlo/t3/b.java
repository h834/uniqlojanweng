package t3;

import b3.d0;
import b3.o;
import b3.r;
import b3.s;
import b3.t;
import b3.u;
import d2.q;
import d2.y;
import java.util.Arrays;
import t3.h;

/* compiled from: FlacReader.java */
/* loaded from: classes.dex */
public final class b extends h {

    /* renamed from: n, reason: collision with root package name */
    public u f31480n;

    /* renamed from: o, reason: collision with root package name */
    public a f31481o;

    /* compiled from: FlacReader.java */
    /* loaded from: classes.dex */
    public static final class a implements f {

        /* renamed from: a, reason: collision with root package name */
        public final u f31482a;

        /* renamed from: b, reason: collision with root package name */
        public final u.a f31483b;

        /* renamed from: c, reason: collision with root package name */
        public long f31484c = -1;

        /* renamed from: d, reason: collision with root package name */
        public long f31485d = -1;

        public a(u uVar, u.a aVar) {
            this.f31482a = uVar;
            this.f31483b = aVar;
        }

        @Override // t3.f
        public final d0 a() {
            boolean z10;
            if (this.f31484c != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.i(z10);
            return new t(this.f31482a, this.f31484c);
        }

        @Override // t3.f
        public final long b(o oVar) {
            long j10 = this.f31485d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f31485d = -1L;
            return j11;
        }

        @Override // t3.f
        public final void c(long j10) {
            long[] jArr = this.f31483b.f6539a;
            this.f31485d = jArr[y.f(jArr, j10, true)];
        }
    }

    @Override // t3.h
    public final long b(q qVar) {
        boolean z10;
        byte[] bArr = qVar.f11343a;
        if (bArr[0] == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return -1L;
        }
        int i10 = (bArr[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            qVar.H(4);
            qVar.B();
        }
        int b9 = r.b(i10, qVar);
        qVar.G(0);
        return b9;
    }

    @Override // t3.h
    public final boolean c(q qVar, long j10, h.a aVar) {
        boolean z10;
        byte[] bArr = qVar.f11343a;
        u uVar = this.f31480n;
        if (uVar == null) {
            u uVar2 = new u(bArr, 17);
            this.f31480n = uVar2;
            aVar.f31516a = uVar2.c(Arrays.copyOfRange(bArr, 9, qVar.f11345c), null);
            return true;
        }
        byte b9 = bArr[0];
        if ((b9 & Byte.MAX_VALUE) == 3) {
            u.a a10 = s.a(qVar);
            u uVar3 = new u(uVar.f6528a, uVar.f6529b, uVar.f6530c, uVar.f6531d, uVar.f6532e, uVar.f6534g, uVar.h, uVar.f6536j, a10, uVar.f6538l);
            this.f31480n = uVar3;
            this.f31481o = new a(uVar3, a10);
            return true;
        }
        if (b9 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return true;
        }
        a aVar2 = this.f31481o;
        if (aVar2 != null) {
            aVar2.f31484c = j10;
            aVar.f31517b = aVar2;
        }
        aVar.f31516a.getClass();
        return false;
    }

    @Override // t3.h
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f31480n = null;
            this.f31481o = null;
        }
    }
}
