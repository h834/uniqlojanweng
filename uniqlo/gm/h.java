package gm;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f14924a;

    public h(f fVar) {
        this.f14924a = fVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        hm.b it = (hm.b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f14924a.f14920j = it;
    }
}
