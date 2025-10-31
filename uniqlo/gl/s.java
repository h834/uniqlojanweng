package gl;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import zr.b0;

/* compiled from: MemberViewModel.kt */
/* loaded from: classes2.dex */
public final class s<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f14908a;

    public s(j jVar) {
        this.f14908a = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.e
    public final void accept(Object obj) {
        List<String> list;
        boolean z10;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        zm.a aVar = (zm.a) pair.f21784a;
        y8.a aVar2 = (y8.a) pair.f21785b;
        boolean z11 = aVar.f39073z;
        j jVar = this.f14908a;
        jVar.W = z11;
        qm.a aVar3 = (qm.a) new jh.h().d(qm.a.class, aVar.A);
        if (aVar3 == null || (list = aVar3.a()) == null) {
            list = b0.f39229a;
        }
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        jVar.X = list;
        String str = aVar2.f36720a;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        jVar.N = str;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        jVar.L.s(Boolean.valueOf(z10));
        jVar.M.s(aVar2.f36721b);
        jVar.Q.s(Boolean.valueOf(aVar.K));
    }
}
