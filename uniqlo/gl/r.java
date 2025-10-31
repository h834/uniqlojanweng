package gl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemberViewModel.kt */
/* loaded from: classes2.dex */
public final class r<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f14907a;

    public r(j jVar) {
        this.f14907a = jVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a(a0.a.k("getPayCompletionStream : ", it), new Object[0]);
        this.f14907a.A.c(it);
    }
}
