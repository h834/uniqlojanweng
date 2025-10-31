package bt;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import ws.e0;

/* compiled from: CoroutineExceptionHandlerImpl.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Collection<e0> f6971a;

    static {
        Iterator q10 = a0.a.q();
        Intrinsics.checkNotNullParameter(q10, "<this>");
        Sequence kVar = new us.k(q10);
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        if (!(kVar instanceof us.a)) {
            kVar = new us.a(kVar);
        }
        f6971a = us.p.e(kVar);
    }
}
