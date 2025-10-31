package ws;

import kotlin.time.a;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;

/* compiled from: Timeout.kt */
/* loaded from: classes2.dex */
public final class l2<U, T extends U> extends bt.v<T> implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public final long f34949e;

    public l2(long j10, @NotNull cs.a<? super U> aVar) {
        super(aVar, aVar.getContext());
        this.f34949e = j10;
    }

    @Override // ws.a, ws.t1
    @NotNull
    public final String M() {
        return super.M() + "(timeMillis=" + this.f34949e + ')';
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (r0 == null) goto L10;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        r0 r0Var;
        String str;
        p0 b9 = q0.b(this.f34890c);
        if (b9 instanceof r0) {
            r0Var = (r0) b9;
        } else {
            r0Var = null;
        }
        long j10 = this.f34949e;
        if (r0Var != null) {
            a.C0281a c0281a = kotlin.time.a.f21848b;
            kotlin.time.b.b(j10, vs.b.MILLISECONDS);
            str = r0Var.h();
        }
        str = "Timed out waiting for " + j10 + " ms";
        s(new TimeoutCancellationException(str, this));
    }
}
