package d4;

import androidx.media3.common.i;
import b3.f0;
import d4.d0;
import java.util.List;

/* compiled from: UserDataReader.java */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final List<androidx.media3.common.i> f11501a;

    /* renamed from: b, reason: collision with root package name */
    public final f0[] f11502b;

    public e0(List<androidx.media3.common.i> list) {
        this.f11501a = list;
        this.f11502b = new f0[list.size()];
    }

    public final void a(long j10, d2.q qVar) {
        if (qVar.f11345c - qVar.f11344b < 9) {
            return;
        }
        int f10 = qVar.f();
        int f11 = qVar.f();
        int v4 = qVar.v();
        if (f10 == 434 && f11 == 1195456820 && v4 == 3) {
            b3.f.b(j10, qVar, this.f11502b);
        }
    }

    public final void b(b3.p pVar, d0.d dVar) {
        boolean z10;
        int i10 = 0;
        while (true) {
            f0[] f0VarArr = this.f11502b;
            if (i10 < f0VarArr.length) {
                dVar.a();
                dVar.b();
                f0 t7 = pVar.t(dVar.f11488d, 3);
                androidx.media3.common.i iVar = this.f11501a.get(i10);
                String str = iVar.f3973t;
                if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                ac.g.b("Invalid closed caption mime type provided: " + str, z10);
                i.a aVar = new i.a();
                dVar.b();
                aVar.f3979a = dVar.f11489e;
                aVar.f3988k = str;
                aVar.f3982d = iVar.f3965d;
                aVar.f3981c = iVar.f3964c;
                aVar.C = iVar.L;
                aVar.f3990m = iVar.f3974v;
                t7.c(new androidx.media3.common.i(aVar));
                f0VarArr[i10] = t7;
                i10++;
            } else {
                return;
            }
        }
    }
}
