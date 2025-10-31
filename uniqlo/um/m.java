package um;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zr.b0;

/* compiled from: StoreSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<jm.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f32740a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(z zVar) {
        super(1);
        this.f32740a = zVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b7, code lost:
    
        if (r7.f28573g != gk.x.NG_STORE) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00c8, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c6, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r7.f28576k, r2.x().f28576k) == false) goto L33;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(jm.b bVar) {
        Iterable iterable;
        gk.x xVar;
        Boolean bool;
        jm.b businessModel = bVar;
        Intrinsics.checkNotNullParameter(businessModel, "businessModel");
        List<jm.a> list = businessModel.f20431b;
        z zVar = this.f32740a;
        zVar.getClass();
        if (list == null) {
            iterable = b0.f39229a;
        } else {
            List<jm.a> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            for (jm.a aVar : list2) {
                String str = aVar.f20429k;
                boolean z10 = zVar.K;
                uk.c cVar = aVar.f20423d;
                if (z10 && cVar != null) {
                    xVar = cVar.f32669b;
                } else {
                    xVar = null;
                }
                Boolean valueOf = Boolean.valueOf(aVar.f20427i);
                if (cVar != null) {
                    bool = Boolean.valueOf(cVar.f32668a);
                } else {
                    bool = null;
                }
                arrayList.add(new qm.g(str, null, null, null, null, null, xVar, valueOf, false, bool, aVar.f20422c, aVar.h, gk.l.RECOMMEND));
            }
            iterable = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            boolean z11 = false;
            if (it.hasNext()) {
                Object next = it.next();
                qm.g gVar = (qm.g) next;
                if (zVar.K) {
                    if (gVar.f28573g != gk.x.NOT_AVAILABLE) {
                        if (!Intrinsics.a(gVar.f28576k, zVar.x().f28576k)) {
                        }
                    }
                    if (z11) {
                        arrayList2.add(next);
                    }
                }
            } else {
                zVar.f32762z.s(!arrayList2.isEmpty());
                zVar.C.c(arrayList2);
                vt.a.f33658a.a("recommended vm : " + arrayList2, new Object[0]);
                return Unit.f21786a;
            }
        }
    }
}
