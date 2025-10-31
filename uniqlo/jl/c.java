package jl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CartBadgeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f20404a;

    public c(b bVar) {
        this.f20404a = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        mm.a it = (mm.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        b bVar = this.f20404a;
        gk.a.G5(bVar, bVar.h.t(it.f23325d), null, 3);
    }
}
