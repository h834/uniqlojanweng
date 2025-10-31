package kl;

import com.facebook.stetho.websocket.CloseCodes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import zr.q;
import zr.z;

/* compiled from: MessageHistoryUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f21437a;

    public c(b bVar) {
        this.f21437a = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006a  */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z10;
        boolean z11;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        List list = (List) pair.f21784a;
        ll.b bVar = (ll.b) pair.f21785b;
        b bVar2 = this.f21437a;
        boolean z12 = false;
        gk.a.G5(bVar2, bVar2.f21429g.g0(0), null, 3);
        List<ll.d> list2 = bVar.f22565c;
        ArrayList items = new ArrayList(q.i(list2));
        for (ll.d dVar : list2) {
            Intrinsics.c(list);
            if (!z.p(list, dVar.f22566a)) {
                Long l10 = dVar.f22572g;
                if (l10 != null) {
                    if (System.currentTimeMillis() - (l10.longValue() * CloseCodes.NORMAL_CLOSURE) <= 259200000) {
                        z11 = true;
                        if (z11) {
                            z10 = true;
                            items.add(new ll.d(dVar.f22566a, dVar.f22567b, dVar.f22568c, dVar.f22569d, dVar.f22570e, dVar.f22571f, dVar.f22572g, dVar.h, dVar.f22573i, dVar.f22574j, dVar.f22575k, dVar.f22576l, z10));
                            list = list;
                            z12 = false;
                        }
                    }
                }
                z11 = z12;
                if (z11) {
                }
            }
            z10 = z12;
            items.add(new ll.d(dVar.f22566a, dVar.f22567b, dVar.f22568c, dVar.f22569d, dVar.f22570e, dVar.f22571f, dVar.f22572g, dVar.h, dVar.f22573i, dVar.f22574j, dVar.f22575k, dVar.f22576l, z10));
            list = list;
            z12 = false;
        }
        String lastMessageId = bVar.f22564b;
        Intrinsics.checkNotNullParameter(lastMessageId, "lastMessageId");
        Intrinsics.checkNotNullParameter(items, "items");
        return new ll.b(bVar.f22563a, lastMessageId, items);
    }
}
