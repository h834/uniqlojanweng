package gk;

import ar.a;
import gk.a;
import gk.o;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseUseCase.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f14816a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f14817b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f14818c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z10, a aVar, d dVar) {
        super(1);
        this.f14816a = z10;
        this.f14817b = aVar;
        this.f14818c = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        o.a b9;
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.i(it, "error on useCase level", new Object[0]);
        if (this.f14816a) {
            a aVar = this.f14817b;
            aVar.getClass();
            b9 = p.b(it, o.a.DEFAULT);
            int i10 = a.C0200a.f14806a[b9.ordinal()];
            a.h hVar = ar.a.f6228c;
            a.m mVar = ar.a.f6230e;
            Function0<Unit> function0 = this.f14818c;
            xq.a aVar2 = aVar.f14805f;
            if (i10 == 1) {
                hr.i iVar = aVar.f14802c.f1515b;
                f fVar = f.f14819a;
                iVar.getClass();
                xq.b d5 = new hr.o(new hr.s(iVar, fVar)).d(new g(function0), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(d5, "subscribe(...)");
                or.a.a(d5, aVar2);
            } else {
                xq.b v4 = wq.j.z(5000L, TimeUnit.MILLISECONDS).v(new h(function0), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, aVar2);
            }
        }
        return Unit.f21786a;
    }
}
