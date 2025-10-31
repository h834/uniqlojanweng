package uj;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import uj.f;
import zr.z;

/* compiled from: NotificationSettingViewModel.kt */
/* loaded from: classes2.dex */
public final class h<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f32646a;

    public h(i iVar) {
        this.f32646a = iVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        vj.b it = (vj.b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<vj.a> list = it.f33498a;
        i iVar = this.f32646a;
        List<vj.a> G = z.G(new g(iVar), list);
        ArrayList arrayList = new ArrayList(zr.q.i(G));
        for (vj.a aVar : G) {
            h1.m<Integer, Boolean> mVar = iVar.u;
            Integer valueOf = Integer.valueOf(aVar.f33496a);
            boolean z10 = aVar.f33497b;
            mVar.put(valueOf, Boolean.valueOf(z10));
            f.Companion.getClass();
            int i10 = aVar.f33496a;
            f a10 = f.a.a(i10);
            iVar.f32647p.v(f.a.a(i10), z10);
            arrayList.add(a10);
        }
        return arrayList;
    }
}
