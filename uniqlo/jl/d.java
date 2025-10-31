package jl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CartBadgeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f20405a;

    public d(b bVar) {
        this.f20405a = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        b bVar = this.f20405a;
        gk.a.G5(bVar, bVar.h.v(), null, 3);
    }
}
