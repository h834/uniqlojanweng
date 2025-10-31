package gk;

import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseUseCase.kt */
/* loaded from: classes2.dex */
public final class j<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f14824a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o.a f14825b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f14826c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o.c f14827d;

    public j(a aVar, o.a aVar2, Function0<Unit> function0, o.c cVar) {
        this.f14824a = aVar;
        this.f14825b = aVar2;
        this.f14826c = function0;
        this.f14827d = cVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.i(it, "error on useCase level", new Object[0]);
        this.f14824a.C5(new o(it, null, p.d(it, this.f14825b), this.f14826c, this.f14827d, 2));
    }
}
