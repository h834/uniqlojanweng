package gk;

import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseUseCase.kt */
/* loaded from: classes2.dex */
public final class c<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f14809a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o.a f14810b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f14811c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o.c f14812d;

    public c(a aVar, o.a aVar2, Function0<Unit> function0, o.c cVar) {
        this.f14809a = aVar;
        this.f14810b = aVar2;
        this.f14811c = function0;
        this.f14812d = cVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.i(it, "error on useCase level", new Object[0]);
        this.f14809a.C5(new o(it, null, p.b(it, this.f14810b), this.f14811c, this.f14812d, 2));
    }
}
