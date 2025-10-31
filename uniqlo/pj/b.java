package pj;

import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WithdrawalUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f27525a;

    public b(c cVar) {
        this.f27525a = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        r8 = gk.p.b(r8, gk.o.a.DEFAULT);
     */
    @Override // yq.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        Exception exc;
        o.a aVar;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof Exception) {
            exc = (Exception) it;
        } else {
            exc = null;
        }
        if (exc == null || aVar == null) {
            aVar = o.a.DEFAULT;
        }
        this.f27525a.C5(new o(it, null, aVar, null, null, 26));
    }
}
