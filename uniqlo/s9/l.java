package s9;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: PaymentCardViewModel.kt */
/* loaded from: classes.dex */
public final class l<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f30619a;

    public l(k kVar) {
        this.f30619a = kVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0119, code lost:
    
        if (r3 != false) goto L51;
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
        Object obj2;
        boolean z11;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        n9.b bVar = (n9.b) pair.f21784a;
        String paymentCardId = (String) pair.f21785b;
        k kVar = this.f30619a;
        kVar.f30604a0 = true;
        ArrayList arrayList = kVar.F;
        if ((!arrayList.isEmpty()) && ((!bVar.b().isEmpty()) || (!bVar.a().isEmpty()))) {
            if (arrayList.size() < bVar.a().size() + bVar.b().size()) {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = bVar.f24307a;
        ArrayList arrayList3 = new ArrayList(zr.q.i(arrayList2));
        Iterator it = arrayList2.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            String str3 = ((n9.a) it.next()).f24303e;
            if (str3 != null) {
                str = str3;
            }
            arrayList3.add(str);
        }
        a.C0488a c0488a = vt.a.f33658a;
        c0488a.a("getDefaultCard BFF code list : " + arrayList3, new Object[0]);
        arrayList.addAll(arrayList3);
        c0488a.a("getDefaultCard " + paymentCardId + " cardIdList= " + arrayList, new Object[0]);
        if (paymentCardId.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !arrayList.contains(paymentCardId)) {
            return new n9.f(null, null, null, "", null, null, null, null, null, 4079);
        }
        Intrinsics.checkNotNullParameter(paymentCardId, "paymentCardId");
        Iterator it2 = bVar.f24307a.iterator();
        while (true) {
            str2 = null;
            if (it2.hasNext()) {
                obj2 = it2.next();
                if (Intrinsics.a(((n9.a) obj2).f24303e, paymentCardId)) {
                    break;
                }
            } else {
                obj2 = null;
                break;
            }
        }
        n9.a aVar = (n9.a) obj2;
        xq.a aVar2 = kVar.f14664d;
        h9.q qVar = kVar.f30606p;
        if (aVar != null) {
            n9.a aVar3 = kVar.f30615z.f15070b;
            if (aVar3 != null) {
                str2 = aVar3.f24303e;
            }
            if (str2 != null) {
                if (paymentCardId.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            String str4 = aVar.f24303e;
            if (str4 != null) {
                str = str4;
            }
            xq.b m4 = qVar.w(str, !Intrinsics.a(str4, paymentCardId)).k(vq.b.a()).m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, aVar2);
            return aVar;
        }
        xq.b m7 = qVar.w("", false).k(vq.b.a()).m();
        Intrinsics.checkNotNullExpressionValue(m7, "subscribe(...)");
        or.a.a(m7, aVar2);
        return new n9.f(null, null, null, null, null, null, null, null, null, 4095);
    }
}
