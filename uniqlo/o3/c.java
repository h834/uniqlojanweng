package o3;

import androidx.fragment.app.x;
import androidx.media3.common.m;
import d2.p;
import d2.q;
import d2.v;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o3.d;
import o3.f;

/* compiled from: SpliceInfoDecoder.java */
/* loaded from: classes.dex */
public final class c extends x {

    /* renamed from: a, reason: collision with root package name */
    public final q f25549a = new q();

    /* renamed from: b, reason: collision with root package name */
    public final p f25550b = new p();

    /* renamed from: c, reason: collision with root package name */
    public v f25551c;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
    
        if (r3 != r5) goto L15;
     */
    @Override // androidx.fragment.app.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m c(h3.b bVar, ByteBuffer byteBuffer) {
        m.b eVar;
        m.b fVar;
        boolean z10;
        long j10;
        long j11;
        int i10;
        ArrayList arrayList;
        long j12;
        long j13;
        boolean z11;
        boolean z12;
        boolean z13;
        int i11;
        int i12;
        int i13;
        boolean z14;
        boolean z15;
        boolean z16;
        long j14;
        long j15;
        boolean z17;
        boolean z18;
        List list;
        long j16;
        long j17;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        int i14;
        int i15;
        int i16;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        long j18;
        boolean z27;
        long j19;
        v vVar = this.f25551c;
        if (vVar != null) {
            long j20 = bVar.f15469q;
            synchronized (vVar) {
                long j21 = vVar.f11357b;
            }
        }
        v vVar2 = new v(bVar.f4392e);
        this.f25551c = vVar2;
        vVar2.a(bVar.f4392e - bVar.f15469q);
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        q qVar = this.f25549a;
        qVar.E(array, limit);
        p pVar = this.f25550b;
        pVar.j(array, limit);
        pVar.m(39);
        long g4 = (pVar.g(1) << 32) | pVar.g(32);
        pVar.m(20);
        int g10 = pVar.g(12);
        int g11 = pVar.g(8);
        qVar.H(14);
        if (g11 != 0) {
            if (g11 != 255) {
                long j22 = 0;
                long j23 = 1;
                long j24 = -9223372036854775807L;
                if (g11 != 4) {
                    if (g11 != 5) {
                        if (g11 != 6) {
                            eVar = null;
                        } else {
                            v vVar3 = this.f25551c;
                            long a10 = g.a(g4, qVar);
                            eVar = new g(a10, vVar3.b(a10));
                        }
                    } else {
                        v vVar4 = this.f25551c;
                        long w10 = qVar.w();
                        if ((qVar.v() & 128) != 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        List emptyList = Collections.emptyList();
                        if (!z18) {
                            int v4 = qVar.v();
                            if ((v4 & 128) != 0) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            if ((v4 & 64) != 0) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            if ((v4 & 32) != 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            if ((v4 & 16) != 0) {
                                z26 = true;
                            } else {
                                z26 = false;
                            }
                            if (z24 && !z26) {
                                j18 = g.a(g4, qVar);
                            } else {
                                j18 = -9223372036854775807L;
                            }
                            if (!z24) {
                                int v10 = qVar.v();
                                ArrayList arrayList2 = new ArrayList(v10);
                                for (int i17 = 0; i17 < v10; i17++) {
                                    int v11 = qVar.v();
                                    if (!z26) {
                                        j19 = g.a(g4, qVar);
                                    } else {
                                        j19 = -9223372036854775807L;
                                    }
                                    arrayList2.add(new d.b(j19, v11, vVar4.b(j19)));
                                }
                                emptyList = arrayList2;
                            }
                            if (z25) {
                                long v12 = qVar.v();
                                if ((v12 & 128) != 0) {
                                    z27 = true;
                                } else {
                                    z27 = false;
                                }
                                j24 = ((((v12 & 1) << 32) | qVar.w()) * 1000) / 90;
                            } else {
                                z27 = false;
                            }
                            int A = qVar.A();
                            int v13 = qVar.v();
                            z22 = z27;
                            i16 = qVar.v();
                            list = emptyList;
                            z19 = z23;
                            i14 = A;
                            i15 = v13;
                            j17 = j24;
                            j16 = j18;
                            z21 = z26;
                            z20 = z24;
                        } else {
                            list = emptyList;
                            j16 = -9223372036854775807L;
                            j17 = -9223372036854775807L;
                            z19 = false;
                            z20 = false;
                            z21 = false;
                            z22 = false;
                            i14 = 0;
                            i15 = 0;
                            i16 = 0;
                        }
                        fVar = new d(w10, z18, z19, z20, z21, j16, vVar4.b(j16), list, z22, j17, i14, i15, i16);
                    }
                } else {
                    int v14 = qVar.v();
                    ArrayList arrayList3 = new ArrayList(v14);
                    int i18 = 0;
                    while (i18 < v14) {
                        long w11 = qVar.w();
                        if ((qVar.v() & 128) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!z10) {
                            int v15 = qVar.v();
                            if ((v15 & 128) != 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if ((v15 & 64) != 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if ((v15 & 32) != 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (z15) {
                                j14 = qVar.w();
                            } else {
                                j14 = -9223372036854775807L;
                            }
                            if (!z15) {
                                int v16 = qVar.v();
                                ArrayList arrayList5 = new ArrayList(v16);
                                int i19 = 0;
                                while (i19 < v16) {
                                    arrayList5.add(new f.b(qVar.v(), qVar.w()));
                                    i19++;
                                    v14 = v14;
                                }
                                i10 = v14;
                                arrayList4 = arrayList5;
                            } else {
                                i10 = v14;
                            }
                            if (z16) {
                                long v17 = qVar.v();
                                j10 = 0;
                                if ((v17 & 128) != 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                j11 = 1;
                                j15 = ((((v17 & 1) << 32) | qVar.w()) * 1000) / 90;
                            } else {
                                j11 = 1;
                                j10 = 0;
                                j15 = -9223372036854775807L;
                                z17 = false;
                            }
                            z13 = z17;
                            arrayList = arrayList4;
                            z11 = z14;
                            z12 = z15;
                            j12 = j14;
                            j13 = j15;
                            i11 = qVar.A();
                            i12 = qVar.v();
                            i13 = qVar.v();
                        } else {
                            j10 = j22;
                            j11 = j23;
                            i10 = v14;
                            arrayList = arrayList4;
                            j12 = -9223372036854775807L;
                            j13 = -9223372036854775807L;
                            z11 = false;
                            z12 = false;
                            z13 = false;
                            i11 = 0;
                            i12 = 0;
                            i13 = 0;
                        }
                        arrayList3.add(new f.c(w11, z10, z11, z12, arrayList, j12, z13, j13, i11, i12, i13));
                        i18++;
                        v14 = i10;
                        j22 = j10;
                        j23 = j11;
                    }
                    fVar = new f(arrayList3);
                }
                eVar = fVar;
            } else {
                long w12 = qVar.w();
                int i20 = g10 - 4;
                byte[] bArr = new byte[i20];
                qVar.d(bArr, 0, i20);
                eVar = new a(w12, bArr, g4);
            }
        } else {
            eVar = new e();
        }
        if (eVar == null) {
            return new m(new m.b[0]);
        }
        return new m(eVar);
    }
}
