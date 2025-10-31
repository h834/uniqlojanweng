package n2;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.hls.SampleQueueMappingException;
import androidx.media3.exoplayer.source.j;
import d2.y;
import h2.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import n2.n;

/* compiled from: HlsSampleStream.java */
/* loaded from: classes.dex */
public final class m implements t2.o {

    /* renamed from: a, reason: collision with root package name */
    public final int f23915a;

    /* renamed from: b, reason: collision with root package name */
    public final n f23916b;

    /* renamed from: c, reason: collision with root package name */
    public int f23917c = -1;

    public m(n nVar, int i10) {
        this.f23916b = nVar;
        this.f23915a = i10;
    }

    public final void a() {
        boolean z10;
        if (this.f23917c == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        n nVar = this.f23916b;
        nVar.c();
        nVar.S.getClass();
        int[] iArr = nVar.S;
        int i10 = this.f23915a;
        int i11 = iArr[i10];
        if (i11 == -1) {
            if (nVar.R.contains(nVar.Q.a(i10))) {
                i11 = -3;
            }
            i11 = -2;
        } else {
            boolean[] zArr = nVar.V;
            if (!zArr[i11]) {
                zArr[i11] = true;
            }
            i11 = -2;
        }
        this.f23917c = i11;
    }

    @Override // t2.o
    public final boolean b() {
        boolean z10;
        boolean z11;
        int i10 = this.f23917c;
        if (i10 == -3) {
            return true;
        }
        if (i10 != -1 && i10 != -3 && i10 != -2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            n nVar = this.f23916b;
            if (!nVar.C() && nVar.D[i10].r(nVar.f23921b0)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return true;
            }
        }
        return false;
    }

    @Override // t2.o
    public final void c() {
        int i10 = this.f23917c;
        n nVar = this.f23916b;
        if (i10 != -2) {
            if (i10 == -1) {
                nVar.E();
                return;
            } else {
                if (i10 != -3) {
                    nVar.E();
                    nVar.D[i10].t();
                    return;
                }
                return;
            }
        }
        nVar.c();
        throw new SampleQueueMappingException(nVar.Q.a(this.f23915a).f4243d[0].f3973t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b4, code lost:
    
        if (r8.get(0).K == false) goto L85;
     */
    @Override // t2.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int l(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        boolean z10;
        int i11;
        int i12;
        int i13;
        androidx.media3.common.i iVar;
        androidx.media3.common.i iVar2;
        boolean z11;
        boolean z12;
        int i14;
        int i15 = this.f23917c;
        if (i15 == -3) {
            decoderInputBuffer.j(4);
            return -4;
        }
        if (i15 != -1 && i15 != -3 && i15 != -2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            n nVar = this.f23916b;
            if (nVar.C()) {
                return -3;
            }
            ArrayList<j> arrayList = nVar.f23935v;
            if (!arrayList.isEmpty()) {
                int i16 = 0;
                while (i16 < arrayList.size() - 1) {
                    int i17 = arrayList.get(i16).f23882k;
                    int length = nVar.D.length;
                    int i18 = 0;
                    while (true) {
                        if (i18 < length) {
                            if (nVar.V[i18]) {
                                n.c cVar = nVar.D[i18];
                                synchronized (cVar) {
                                    int o10 = cVar.o(cVar.f5161s);
                                    if (cVar.f5161s != cVar.f5158p) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        i14 = cVar.f5152j[o10];
                                    } else {
                                        i14 = cVar.C;
                                    }
                                }
                                if (i14 == i17) {
                                    z11 = false;
                                    break;
                                }
                            }
                            i18++;
                        } else {
                            z11 = true;
                            break;
                        }
                    }
                    if (!z11) {
                        break;
                    }
                    i16++;
                }
                y.P(0, i16, arrayList);
                j jVar = arrayList.get(0);
                androidx.media3.common.i iVar3 = jVar.f31994d;
                if (!iVar3.equals(nVar.O)) {
                    j.a aVar = nVar.f23933s;
                    int i19 = nVar.f23920b;
                    int i20 = jVar.f31995e;
                    Object obj = jVar.f31996f;
                    long j10 = jVar.f31997g;
                    iVar2 = iVar3;
                    aVar.b(i19, iVar3, i20, obj, j10);
                } else {
                    iVar2 = iVar3;
                }
                nVar.O = iVar2;
            }
            if (!arrayList.isEmpty()) {
                i11 = 0;
            } else {
                i11 = 0;
            }
            int v4 = nVar.D[i15].v(j0Var, decoderInputBuffer, i10, nVar.f23921b0);
            if (v4 == -5) {
                androidx.media3.common.i iVar4 = (androidx.media3.common.i) j0Var.f15337c;
                iVar4.getClass();
                if (i15 == nVar.J) {
                    n.c cVar2 = nVar.D[i15];
                    synchronized (cVar2) {
                        int o11 = cVar2.o(cVar2.f5161s);
                        if (cVar2.f5161s != cVar2.f5158p) {
                            i12 = 1;
                        } else {
                            i12 = i11;
                        }
                        if (i12 != 0) {
                            i13 = cVar2.f5152j[o11];
                        } else {
                            i13 = cVar2.C;
                        }
                    }
                    while (i11 < arrayList.size() && arrayList.get(i11).f23882k != i13) {
                        i11++;
                    }
                    if (i11 < arrayList.size()) {
                        iVar = arrayList.get(i11).f31994d;
                    } else {
                        iVar = nVar.N;
                        iVar.getClass();
                    }
                    iVar4 = iVar4.e(iVar);
                }
                j0Var.f15337c = iVar4;
            }
            return v4;
        }
        return -3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        if (r7.hasNext() != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        r2 = r7.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        if (r7.hasNext() != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004f, code lost:
    
        r7 = r2;
     */
    @Override // t2.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o(long j10) {
        boolean z10;
        j jVar;
        int i10 = this.f23917c;
        if (i10 != -1 && i10 != -3 && i10 != -2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return 0;
        }
        n nVar = this.f23916b;
        if (nVar.C()) {
            return 0;
        }
        n.c cVar = nVar.D[i10];
        int p10 = cVar.p(j10, nVar.f23921b0);
        ArrayList<j> arrayList = nVar.f23935v;
        if (arrayList instanceof Collection) {
            if (!arrayList.isEmpty()) {
                jVar = arrayList.get(arrayList.size() - 1);
            }
            jVar = null;
        } else {
            Iterator<j> it = arrayList.iterator();
        }
        j jVar2 = jVar;
        if (jVar2 != null && !jVar2.K) {
            p10 = Math.min(p10, jVar2.g(i10) - (cVar.f5159q + cVar.f5161s));
        }
        cVar.y(p10);
        return p10;
    }
}
