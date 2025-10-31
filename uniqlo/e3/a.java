package e3;

import b3.e;
import b3.o;
import b3.r;
import b3.u;
import d2.q;
import java.util.Objects;

/* compiled from: FlacBinarySearchSeeker.java */
/* loaded from: classes.dex */
public final class a extends e {

    /* compiled from: FlacBinarySearchSeeker.java */
    /* renamed from: e3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0171a implements e.f {

        /* renamed from: a, reason: collision with root package name */
        public final u f12427a;

        /* renamed from: b, reason: collision with root package name */
        public final int f12428b;

        /* renamed from: c, reason: collision with root package name */
        public final r.a f12429c = new r.a();

        public C0171a(u uVar, int i10) {
            this.f12427a = uVar;
            this.f12428b = i10;
        }

        @Override // b3.e.f
        public final e.C0071e a(o oVar, long j10) {
            long position = oVar.getPosition();
            long c10 = c(oVar);
            long e10 = oVar.e();
            oVar.f(Math.max(6, this.f12427a.f6530c));
            long c11 = c(oVar);
            long e11 = oVar.e();
            if (c10 <= j10 && c11 > j10) {
                return e.C0071e.a(e10);
            }
            if (c11 <= j10) {
                return new e.C0071e(c11, -2, e11);
            }
            return new e.C0071e(c10, -1, position);
        }

        public final long c(o oVar) {
            r.a aVar;
            u uVar;
            int h;
            while (true) {
                long e10 = oVar.e();
                long length = oVar.getLength() - 6;
                aVar = this.f12429c;
                uVar = this.f12427a;
                if (e10 >= length) {
                    break;
                }
                long e11 = oVar.e();
                byte[] bArr = new byte[2];
                int i10 = 0;
                boolean a10 = false;
                oVar.l(bArr, 0, 2);
                int i11 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
                int i12 = this.f12428b;
                if (i11 != i12) {
                    oVar.i();
                    oVar.f((int) (e11 - oVar.getPosition()));
                } else {
                    q qVar = new q(16);
                    System.arraycopy(bArr, 0, qVar.f11343a, 0, 2);
                    byte[] bArr2 = qVar.f11343a;
                    while (i10 < 14 && (h = oVar.h(bArr2, 2 + i10, 14 - i10)) != -1) {
                        i10 += h;
                    }
                    qVar.F(i10);
                    oVar.i();
                    oVar.f((int) (e11 - oVar.getPosition()));
                    a10 = r.a(qVar, uVar, i12, aVar);
                }
                if (a10) {
                    break;
                }
                oVar.f(1);
            }
            if (oVar.e() >= oVar.getLength() - 6) {
                oVar.f((int) (oVar.getLength() - oVar.e()));
                return uVar.f6536j;
            }
            return aVar.f6525a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(u uVar, int i10, long j10, long j11) {
        super(r1, r2, r3, r5, j10, j11, r8 + r10, Math.max(6, r7));
        long j12;
        long j13;
        long j14;
        Objects.requireNonNull(uVar);
        a1.b bVar = new a1.b(uVar, 3);
        C0171a c0171a = new C0171a(uVar, i10);
        long b9 = uVar.b();
        long j15 = uVar.f6536j;
        int i11 = uVar.f6530c;
        int i12 = uVar.f6531d;
        if (i12 > 0) {
            j13 = (i12 + i11) / 2;
            j14 = 1;
        } else {
            int i13 = uVar.f6529b;
            int i14 = uVar.f6528a;
            if (i14 == i13 && i14 > 0) {
                j12 = i14;
            } else {
                j12 = 4096;
            }
            j13 = ((j12 * uVar.f6534g) * uVar.h) / 8;
            j14 = 64;
        }
    }
}
