package kl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import sk.a1;
import sk.h2;
import sk.v;
import sk.w;
import sk.x;
import zr.z;

/* compiled from: MessageListViewModel.kt */
/* loaded from: classes2.dex */
public final class h<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f21454a;

    public h(g gVar) {
        this.f21454a = gVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        ll.a aVar;
        w it = (w) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        v a10 = it.a(-1);
        this.f21454a.getClass();
        List<x> list = a10.f31102a;
        ArrayList arrayList = new ArrayList();
        for (x xVar : list) {
            androidx.datastore.preferences.protobuf.m mVar = xVar.f31125a;
            boolean z10 = mVar instanceof sk.f;
            List<? extends sk.m> list2 = xVar.f31126b;
            if (z10) {
                aVar = new ll.a(((sk.f) mVar).f30908a, list2.get(0));
            } else {
                String str = null;
                if (mVar instanceof a1) {
                    h2 h2Var = (h2) z.v(((a1) mVar).f30874a);
                    if (h2Var != null) {
                        str = h2Var.f30950a;
                    }
                    if (str == null) {
                        str = "";
                    }
                    aVar = new ll.a(str, list2.get(0));
                } else {
                    aVar = null;
                }
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }
}
