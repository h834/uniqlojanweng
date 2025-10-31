package d4;

import androidx.media3.common.i;
import b3.f0;
import d4.d0;
import java.util.List;

/* compiled from: SeiReader.java */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final List<androidx.media3.common.i> f11744a;

    /* renamed from: b, reason: collision with root package name */
    public final f0[] f11745b;

    public z(List<androidx.media3.common.i> list) {
        this.f11744a = list;
        this.f11745b = new f0[list.size()];
    }

    public final void a(b3.p pVar, d0.d dVar) {
        boolean z10;
        int i10 = 0;
        while (true) {
            f0[] f0VarArr = this.f11745b;
            if (i10 < f0VarArr.length) {
                dVar.a();
                dVar.b();
                f0 t7 = pVar.t(dVar.f11488d, 3);
                androidx.media3.common.i iVar = this.f11744a.get(i10);
                String str = iVar.f3973t;
                if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                ac.g.b("Invalid closed caption mime type provided: " + str, z10);
                String str2 = iVar.f3962a;
                if (str2 == null) {
                    dVar.b();
                    str2 = dVar.f11489e;
                }
                i.a aVar = new i.a();
                aVar.f3979a = str2;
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
