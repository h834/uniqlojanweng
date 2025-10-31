package i4;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import ms.j;
import ws.n0;
import x.b;
import x.d;

/* compiled from: CoroutineAdapter.kt */
/* loaded from: classes.dex */
public final class a extends j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<Object> f16872a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0<Object> f16873b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b<Object> bVar, n0<Object> n0Var) {
        super(1);
        this.f16872a = bVar;
        this.f16873b = n0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        boolean z10 = false;
        b<Object> bVar = this.f16872a;
        if (th3 != null) {
            if (th3 instanceof CancellationException) {
                bVar.f35048d = true;
                d<Object> dVar = bVar.f35046b;
                if (dVar != null && dVar.f35050b.cancel(true)) {
                    z10 = true;
                }
                if (z10) {
                    bVar.f35045a = null;
                    bVar.f35046b = null;
                    bVar.f35047c = null;
                }
            } else {
                bVar.f35048d = true;
                d<Object> dVar2 = bVar.f35046b;
                if (dVar2 != null && dVar2.f35050b.p(th3)) {
                    z10 = true;
                }
                if (z10) {
                    bVar.f35045a = null;
                    bVar.f35046b = null;
                    bVar.f35047c = null;
                }
            }
        } else {
            Object completed = this.f16873b.getCompleted();
            bVar.f35048d = true;
            d<Object> dVar3 = bVar.f35046b;
            if (dVar3 != null && dVar3.f35050b.o(completed)) {
                z10 = true;
            }
            if (z10) {
                bVar.f35045a = null;
                bVar.f35046b = null;
                bVar.f35047c = null;
            }
        }
        return Unit.f21786a;
    }
}
