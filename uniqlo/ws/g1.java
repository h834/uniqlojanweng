package ws;

import java.io.Closeable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import ws.d0;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
public abstract class g1 extends d0 implements Closeable {
    static {
        d0.a baseKey = d0.f34915b;
        Intrinsics.checkNotNullParameter(baseKey, "baseKey");
        f1 safeCast = f1.f34933a;
        Intrinsics.checkNotNullParameter(safeCast, "safeCast");
        if (baseKey instanceof kotlin.coroutines.b) {
            CoroutineContext.b<?> bVar = baseKey.f21792b;
        }
    }
}
