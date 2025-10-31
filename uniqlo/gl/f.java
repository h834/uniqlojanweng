package gl;

import com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException;
import gk.o;
import gl.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemberUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f14875a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f14876b;

    public f(h hVar, j.b bVar) {
        this.f14875a = hVar;
        this.f14876b = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        o.a aVar;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof NetworkNotAvailableException) {
            aVar = o.a.OFFLINE;
        } else {
            aVar = o.a.LINKAGE;
        }
        this.f14875a.C5(new gk.o(it, null, aVar, this.f14876b, o.c.RETRY, 2));
    }
}
