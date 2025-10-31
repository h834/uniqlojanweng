package kl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MessageListViewModel.kt */
/* loaded from: classes2.dex */
public final class i<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f21455a;

    public i(g gVar) {
        this.f21455a = gVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        g gVar = this.f21455a;
        boolean z10 = true;
        gVar.f21451w.s(!it.isEmpty());
        h1.n nVar = gVar.f21452x;
        if (it.size() <= 1) {
            z10 = false;
        }
        nVar.s(z10);
    }
}
