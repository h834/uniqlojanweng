package bt;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: Scopes.kt */
/* loaded from: classes2.dex */
public class v<T> extends ws.a<T> implements es.d {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final cs.a<T> f7006d;

    public v(@NotNull cs.a aVar, @NotNull CoroutineContext coroutineContext) {
        super(coroutineContext, true);
        this.f7006d = aVar;
    }

    @Override // ws.t1
    public final boolean J() {
        return true;
    }

    @Override // ws.a
    public void X(Object obj) {
        this.f7006d.resumeWith(ws.z.a(obj));
    }

    @Override // es.d
    public final es.d getCallerFrame() {
        cs.a<T> aVar = this.f7006d;
        if (aVar instanceof es.d) {
            return (es.d) aVar;
        }
        return null;
    }

    @Override // ws.t1
    public void q(Object obj) {
        j.c(ds.b.c(this.f7006d), ws.z.a(obj), null);
    }
}
