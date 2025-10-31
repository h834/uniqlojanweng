package d4;

import b3.e;

/* compiled from: TsBinarySearchSeeker.java */
/* loaded from: classes.dex */
public final class a0 extends b3.e {

    /* compiled from: TsBinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static final class a implements e.f {

        /* renamed from: a, reason: collision with root package name */
        public final d2.v f11418a;

        /* renamed from: b, reason: collision with root package name */
        public final d2.q f11419b = new d2.q();

        /* renamed from: c, reason: collision with root package name */
        public final int f11420c;

        /* renamed from: d, reason: collision with root package name */
        public final int f11421d;

        public a(int i10, d2.v vVar, int i11) {
            this.f11420c = i10;
            this.f11418a = vVar;
            this.f11421d = i11;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
        
            if (r12 == (-9223372036854775807L)) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
        
            return new b3.e.C0071e(r12, -2, r5 + r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x009e, code lost:
        
            return b3.e.C0071e.f6462d;
         */
        @Override // b3.e.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final e.C0071e a(b3.o oVar, long j10) {
            long position = oVar.getPosition();
            int min = (int) Math.min(this.f11421d, oVar.getLength() - position);
            d2.q qVar = this.f11419b;
            qVar.D(min);
            oVar.l(qVar.f11343a, 0, min);
            int i10 = qVar.f11345c;
            long j11 = -1;
            long j12 = -1;
            long j13 = -9223372036854775807L;
            while (true) {
                int i11 = qVar.f11345c;
                int i12 = qVar.f11344b;
                if (i11 - i12 < 188) {
                    break;
                }
                byte[] bArr = qVar.f11343a;
                while (i12 < i10 && bArr[i12] != 71) {
                    i12++;
                }
                int i13 = i12 + 188;
                if (i13 > i10) {
                    break;
                }
                long y10 = ac.g.y(i12, this.f11420c, qVar);
                if (y10 != -9223372036854775807L) {
                    long b9 = this.f11418a.b(y10);
                    if (b9 > j10) {
                        if (j13 == -9223372036854775807L) {
                            return new e.C0071e(b9, -1, position);
                        }
                        return e.C0071e.a(position + j12);
                    }
                    if (100000 + b9 > j10) {
                        return e.C0071e.a(position + i12);
                    }
                    j13 = b9;
                    j12 = i12;
                }
                qVar.G(i13);
                j11 = i13;
            }
        }

        @Override // b3.e.f
        public final void b() {
            byte[] bArr = d2.y.f11366f;
            d2.q qVar = this.f11419b;
            qVar.getClass();
            qVar.E(bArr, bArr.length);
        }
    }

    public a0(d2.v vVar, long j10, long j11, int i10, int i11) {
        super(new e.b(), new a(i10, vVar, i11), j10, j10 + 1, 0L, j11, 188L, 940);
    }
}
