package es;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContinuationImpl.kt */
/* loaded from: classes2.dex */
public abstract class h extends a {
    public h(cs.a<Object> aVar) {
        super(aVar);
        boolean z10;
        if (aVar != null) {
            if (aVar.getContext() == kotlin.coroutines.e.f21798a) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @Override // cs.a
    @NotNull
    public final CoroutineContext getContext() {
        return kotlin.coroutines.e.f21798a;
    }
}
