package h9;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class c0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15638a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f15639b;

    public c0(boolean z10, q qVar) {
        this.f15638a = z10;
        this.f15639b = qVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0084, code lost:
    
        if (r4 == false) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        String str;
        boolean z10;
        String str2;
        String str3;
        Object obj2;
        boolean z11;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        k9.c cVar = (k9.c) pair.f21784a;
        String id2 = (String) pair.f21785b;
        a.C0488a c0488a = vt.a.f33658a;
        c0488a.a("getDefaultCard accounts = " + cVar, new Object[0]);
        c0488a.a("getDefaultCard  = " + id2, new Object[0]);
        Intrinsics.c(cVar);
        String str4 = "";
        if (id2 == null) {
            str = "";
        } else {
            str = id2;
        }
        n9.b bVar = new n9.b(cVar, str);
        ArrayList arrayList = bVar.f24307a;
        if (!arrayList.isEmpty()) {
            Intrinsics.c(id2);
            if (id2.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                Intrinsics.checkNotNullParameter(id2, "id");
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (Intrinsics.a(((n9.a) obj2).f24303e, id2)) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                if (obj2 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            a.C0488a c0488a2 = vt.a.f33658a;
            StringBuilder o10 = a0.f.o("getPaymentCards t: ", id2, " , ");
            ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((n9.a) it2.next()).f24303e);
            }
            o10.append(arrayList2);
            c0488a2.a(o10.toString(), new Object[0]);
            boolean z12 = this.f15638a;
            q qVar = this.f15639b;
            if (z12) {
                n9.a c10 = bVar.c();
                if (c10 == null || (str2 = c10.f24303e) == null) {
                    str2 = "";
                }
                zq.b.dispose((cr.j) qVar.w(str2, true).m());
                if (c10 != null) {
                    qVar.B.c(c10);
                }
                if (c10 != null && (str3 = c10.f24303e) != null) {
                    str4 = str3;
                }
                return new Pair(bVar, str4);
            }
            zq.b.dispose((cr.j) qVar.w("", true).m());
            return new Pair(bVar, "");
        }
        return new Pair(bVar, id2);
    }
}
