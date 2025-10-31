package gl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemberUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f14874a;

    public e(h hVar) {
        this.f14874a = hVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f14874a.f14883m.c(it);
    }
}
