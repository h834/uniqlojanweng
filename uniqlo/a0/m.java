package a0;

import a0.g;

/* compiled from: Optimizer.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean[] f112a = new boolean[3];

    public static void a(h hVar, y.d dVar, g gVar) {
        gVar.f60p = -1;
        gVar.f62q = -1;
        g.b bVar = hVar.V[0];
        g.b bVar2 = g.b.WRAP_CONTENT;
        g.b[] bVarArr = gVar.V;
        if (bVar != bVar2 && bVarArr[0] == g.b.MATCH_PARENT) {
            e eVar = gVar.K;
            int i10 = eVar.f30g;
            int r10 = hVar.r();
            e eVar2 = gVar.M;
            int i11 = r10 - eVar2.f30g;
            eVar.f31i = dVar.k(eVar);
            eVar2.f31i = dVar.k(eVar2);
            dVar.d(eVar.f31i, i10);
            dVar.d(eVar2.f31i, i11);
            gVar.f60p = 2;
            gVar.f36b0 = i10;
            int i12 = i11 - i10;
            gVar.X = i12;
            int i13 = gVar.e0;
            if (i12 < i13) {
                gVar.X = i13;
            }
        }
        if (hVar.V[1] != bVar2 && bVarArr[1] == g.b.MATCH_PARENT) {
            e eVar3 = gVar.L;
            int i14 = eVar3.f30g;
            int l10 = hVar.l();
            e eVar4 = gVar.N;
            int i15 = l10 - eVar4.f30g;
            eVar3.f31i = dVar.k(eVar3);
            eVar4.f31i = dVar.k(eVar4);
            dVar.d(eVar3.f31i, i14);
            dVar.d(eVar4.f31i, i15);
            if (gVar.f40d0 > 0 || gVar.f49j0 == 8) {
                e eVar5 = gVar.O;
                eVar5.f31i = dVar.k(eVar5);
                dVar.d(eVar5.f31i, gVar.f40d0 + i14);
            }
            gVar.f62q = 2;
            gVar.f38c0 = i14;
            int i16 = i15 - i14;
            gVar.Y = i16;
            int i17 = gVar.f43f0;
            if (i16 < i17) {
                gVar.Y = i17;
            }
        }
    }

    public static final boolean b(int i10, int i11) {
        if ((i10 & i11) == i11) {
            return true;
        }
        return false;
    }
}
