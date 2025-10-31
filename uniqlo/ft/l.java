package ft;

import bt.w;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: Semaphore.kt */
/* loaded from: classes2.dex */
public final class l extends w<l> {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final AtomicReferenceArray f14506e;

    public l(long j10, l lVar, int i10) {
        super(j10, lVar, i10);
        this.f14506e = new AtomicReferenceArray(k.f14505f);
    }

    @Override // bt.w
    public final int f() {
        return k.f14505f;
    }

    @Override // bt.w
    public final void g(int i10, @NotNull CoroutineContext coroutineContext) {
        this.f14506e.set(i10, k.f14504e);
        h();
    }

    @NotNull
    public final String toString() {
        return "SemaphoreSegment[id=" + this.f7008c + ", hashCode=" + hashCode() + ']';
    }
}
