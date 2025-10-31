package kl;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MessageListViewModel.kt */
/* loaded from: classes2.dex */
public final class l<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f21458a;

    public l(g gVar) {
        this.f21458a = gVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean z10;
        boolean z11;
        List messages = (List) obj;
        Intrinsics.checkNotNullParameter(messages, "messages");
        for (ll.e eVar : ll.e.values()) {
            LinkedHashMap linkedHashMap = this.f21458a.f21449t;
            List list = messages;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    z10 = true;
                    if (((ll.d) it.next()).f22575k == eVar.getValue()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        break;
                    }
                }
            }
            z10 = false;
            linkedHashMap.put(eVar, Boolean.valueOf(z10));
        }
    }
}
