package q5;

import androidx.work.impl.WorkDatabase;
import g5.p;
import h5.l0;
import h5.r0;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: CancelWorkRunnable.java */
/* loaded from: classes.dex */
public abstract class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final h5.o f28114a = new h5.o();

    public static void a(l0 l0Var, String str) {
        r0 b9;
        WorkDatabase workDatabase = l0Var.f15494c;
        p5.t u = workDatabase.u();
        p5.b p10 = workDatabase.p();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            g5.s s10 = u.s(str2);
            if (s10 != g5.s.SUCCEEDED && s10 != g5.s.FAILED) {
                u.v(str2);
            }
            linkedList.addAll(p10.a(str2));
        }
        h5.r rVar = l0Var.f15497f;
        synchronized (rVar.f15527k) {
            g5.l.d().a(h5.r.f15517l, "Processor cancelling " + str);
            rVar.f15525i.add(str);
            b9 = rVar.b(str);
        }
        h5.r.d(str, b9, 1);
        Iterator<h5.t> it = l0Var.f15496e.iterator();
        while (it.hasNext()) {
            it.next().c(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        h5.o oVar = this.f28114a;
        try {
            b();
            oVar.a(g5.p.f14617a);
        } catch (Throwable th2) {
            oVar.a(new p.a.C0194a(th2));
        }
    }
}
