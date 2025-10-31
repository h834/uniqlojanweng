package q5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import g5.p;
import h5.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import p5.s;

/* compiled from: EnqueueRunnable.java */
/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: c, reason: collision with root package name */
    public static final String f28115c = g5.l.f("EnqueueRunnable");

    /* renamed from: a, reason: collision with root package name */
    public final h5.y f28116a;

    /* renamed from: b, reason: collision with root package name */
    public final h5.o f28117b;

    public e(@NonNull h5.y yVar) {
        h5.o oVar = new h5.o();
        this.f28116a = yVar;
        this.f28117b = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d3  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(@NonNull h5.y yVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Iterator<? extends g5.t> it;
        boolean z19;
        boolean z20;
        Iterator<? extends g5.t> it2;
        p5.b bVar;
        boolean z21;
        boolean z22;
        List<h5.y> list = yVar.f15568p;
        String str = f28115c;
        if (list != null) {
            z10 = false;
            for (h5.y yVar2 : list) {
                if (!yVar2.f15569q) {
                    z10 |= a(yVar2);
                } else {
                    g5.l.d().g(str, "Already enqueued work ids (" + TextUtils.join(", ", yVar2.f15566f) + ")");
                }
            }
        } else {
            z10 = false;
        }
        String[] strArr = (String[]) h5.y.g0(yVar).toArray(new String[0]);
        l0 l0Var = yVar.f15562b;
        l0Var.f15493b.f5979c.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        if (strArr != null && strArr.length > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        WorkDatabase workDatabase = l0Var.f15494c;
        if (z11) {
            z13 = false;
            z14 = false;
            z12 = true;
            for (String str2 : strArr) {
                p5.s t7 = workDatabase.u().t(str2);
                if (t7 == null) {
                    g5.l.d().b(str, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    break;
                }
                g5.s sVar = t7.f27070b;
                if (sVar == g5.s.SUCCEEDED) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z12 &= z22;
                if (sVar == g5.s.FAILED) {
                    z14 = true;
                } else if (sVar == g5.s.CANCELLED) {
                    z13 = true;
                }
            }
        } else {
            z12 = true;
            z13 = false;
            z14 = false;
        }
        String str3 = yVar.f15563c;
        boolean z23 = !TextUtils.isEmpty(str3);
        if (z23 && !z11) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (z15) {
            ArrayList f10 = workDatabase.u().f(str3);
            if (!f10.isEmpty()) {
                g5.e eVar = g5.e.APPEND;
                g5.e eVar2 = yVar.f15564d;
                if (eVar2 != eVar && eVar2 != g5.e.APPEND_OR_REPLACE) {
                    if (eVar2 == g5.e.KEEP) {
                        Iterator it3 = f10.iterator();
                        while (it3.hasNext()) {
                            g5.s sVar2 = ((s.a) it3.next()).f27091b;
                            boolean z24 = z11;
                            if (sVar2 != g5.s.ENQUEUED && sVar2 != g5.s.RUNNING) {
                                z11 = z24;
                            }
                            z16 = z10;
                            z20 = true;
                            z19 = false;
                        }
                    }
                    boolean z25 = z11;
                    new c(l0Var, str3).run();
                    p5.t u = workDatabase.u();
                    Iterator it4 = f10.iterator();
                    while (it4.hasNext()) {
                        u.a(((s.a) it4.next()).f27090a);
                    }
                    z16 = z10;
                    z17 = z25;
                    z18 = true;
                    it = yVar.f15565e.iterator();
                    while (it.hasNext()) {
                    }
                    z19 = z18;
                    z20 = true;
                    yVar.f15569q = z20;
                    return z16 | z19;
                }
                p5.b p10 = workDatabase.p();
                ArrayList arrayList = new ArrayList();
                Iterator it5 = f10.iterator();
                while (it5.hasNext()) {
                    Iterator it6 = it5;
                    s.a aVar = (s.a) it5.next();
                    boolean z26 = z10;
                    if (!p10.d(aVar.f27090a)) {
                        g5.s sVar3 = g5.s.SUCCEEDED;
                        bVar = p10;
                        g5.s sVar4 = aVar.f27091b;
                        if (sVar4 == sVar3) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        boolean z27 = z21 & z12;
                        if (sVar4 == g5.s.FAILED) {
                            z14 = true;
                        } else if (sVar4 == g5.s.CANCELLED) {
                            z13 = true;
                        }
                        arrayList.add(aVar.f27090a);
                        z12 = z27;
                    } else {
                        bVar = p10;
                    }
                    p10 = bVar;
                    it5 = it6;
                    z10 = z26;
                }
                z16 = z10;
                ArrayList arrayList2 = arrayList;
                arrayList2 = arrayList;
                if (eVar2 == g5.e.APPEND_OR_REPLACE && (z13 || z14)) {
                    p5.t u10 = workDatabase.u();
                    Iterator it7 = u10.f(str3).iterator();
                    while (it7.hasNext()) {
                        u10.a(((s.a) it7.next()).f27090a);
                    }
                    z13 = false;
                    z14 = false;
                    arrayList2 = Collections.emptyList();
                }
                strArr = (String[]) arrayList2.toArray(strArr);
                if (strArr.length > 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = false;
                it = yVar.f15565e.iterator();
                while (it.hasNext()) {
                    g5.t next = it.next();
                    p5.s workSpec = next.f14621b;
                    if (z17 && !z12) {
                        if (z14) {
                            it2 = it;
                            workSpec.f27070b = g5.s.FAILED;
                        } else {
                            it2 = it;
                            if (z13) {
                                workSpec.f27070b = g5.s.CANCELLED;
                            } else {
                                workSpec.f27070b = g5.s.BLOCKED;
                            }
                        }
                    } else {
                        it2 = it;
                        workSpec.f27081n = currentTimeMillis;
                    }
                    long j10 = currentTimeMillis;
                    if (workSpec.f27070b == g5.s.ENQUEUED) {
                        z18 = true;
                    }
                    p5.t u11 = workDatabase.u();
                    List<h5.t> schedulers = l0Var.f15496e;
                    Intrinsics.checkNotNullParameter(schedulers, "schedulers");
                    Intrinsics.checkNotNullParameter(workSpec, "workSpec");
                    u11.b(workSpec);
                    UUID uuid = next.f14620a;
                    if (z17) {
                        int length = strArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            l0 l0Var2 = l0Var;
                            String str4 = strArr[i10];
                            int i11 = length;
                            String uuid2 = uuid.toString();
                            Intrinsics.checkNotNullExpressionValue(uuid2, "id.toString()");
                            workDatabase.p().b(new p5.a(uuid2, str4));
                            i10++;
                            l0Var = l0Var2;
                            strArr = strArr;
                            length = i11;
                        }
                    }
                    String[] strArr2 = strArr;
                    l0 l0Var3 = l0Var;
                    p5.x v4 = workDatabase.v();
                    String uuid3 = uuid.toString();
                    Intrinsics.checkNotNullExpressionValue(uuid3, "id.toString()");
                    v4.c(uuid3, next.f14622c);
                    if (z23) {
                        p5.n s10 = workDatabase.s();
                        String uuid4 = uuid.toString();
                        Intrinsics.checkNotNullExpressionValue(uuid4, "id.toString()");
                        s10.a(new p5.m(str3, uuid4));
                    }
                    it = it2;
                    l0Var = l0Var3;
                    currentTimeMillis = j10;
                    strArr = strArr2;
                }
                z19 = z18;
                z20 = true;
                yVar.f15569q = z20;
                return z16 | z19;
            }
        }
        z16 = z10;
        z17 = z11;
        z18 = false;
        it = yVar.f15565e.iterator();
        while (it.hasNext()) {
        }
        z19 = z18;
        z20 = true;
        yVar.f15569q = z20;
        return z16 | z19;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h5.o oVar = this.f28117b;
        h5.y yVar = this.f28116a;
        try {
            yVar.getClass();
            l0 l0Var = yVar.f15562b;
            if (!h5.y.f0(yVar, new HashSet())) {
                WorkDatabase workDatabase = l0Var.f15494c;
                workDatabase.c();
                try {
                    f.a(workDatabase, l0Var.f15493b, yVar);
                    boolean a10 = a(yVar);
                    workDatabase.n();
                    if (a10) {
                        n.a(l0Var.f15492a, RescheduleReceiver.class, true);
                        h5.v.b(l0Var.f15493b, l0Var.f15494c, l0Var.f15496e);
                    }
                    oVar.a(g5.p.f14617a);
                    return;
                } finally {
                    workDatabase.j();
                }
            }
            throw new IllegalStateException("WorkContinuation has cycles (" + yVar + ")");
        } catch (Throwable th2) {
            oVar.a(new p.a.C0194a(th2));
        }
    }
}
