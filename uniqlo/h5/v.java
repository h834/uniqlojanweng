package h5;

import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Schedulers.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public static final String f15557a = g5.l.f("Schedulers");

    public static void a(p5.t tVar, a7.g gVar, List list) {
        if (list.size() > 0) {
            gVar.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                tVar.e(currentTimeMillis, ((p5.s) it.next()).f27069a);
            }
        }
    }

    public static void b(@NonNull androidx.work.a aVar, @NonNull WorkDatabase workDatabase, List<t> list) {
        if (list != null && list.size() != 0) {
            p5.t u = workDatabase.u();
            workDatabase.c();
            try {
                ArrayList r10 = u.r();
                a(u, aVar.f5979c, r10);
                ArrayList i10 = u.i(aVar.f5985j);
                a(u, aVar.f5979c, i10);
                i10.addAll(r10);
                ArrayList c10 = u.c();
                workDatabase.n();
                workDatabase.j();
                if (i10.size() > 0) {
                    p5.s[] sVarArr = (p5.s[]) i10.toArray(new p5.s[i10.size()]);
                    for (t tVar : list) {
                        if (tVar.a()) {
                            tVar.d(sVarArr);
                        }
                    }
                }
                if (c10.size() > 0) {
                    p5.s[] sVarArr2 = (p5.s[]) c10.toArray(new p5.s[c10.size()]);
                    for (t tVar2 : list) {
                        if (!tVar2.a()) {
                            tVar2.d(sVarArr2);
                        }
                    }
                }
            } catch (Throwable th2) {
                workDatabase.j();
                throw th2;
            }
        }
    }
}
