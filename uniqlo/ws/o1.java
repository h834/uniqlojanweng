package ws;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Job.kt */
/* loaded from: classes2.dex */
public interface o1 extends CoroutineContext.Element {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f34962n = 0;

    /* compiled from: Job.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static /* synthetic */ y0 a(o1 o1Var, boolean z10, s1 s1Var, int i10) {
            boolean z11 = false;
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = true;
            }
            return o1Var.invokeOnCompletion(z10, z11, s1Var);
        }
    }

    /* compiled from: Job.kt */
    /* loaded from: classes2.dex */
    public static final class b implements CoroutineContext.b<o1> {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f34963a = new b();
    }

    @NotNull
    q attachChild(@NotNull s sVar);

    /* synthetic */ void cancel();

    void cancel(CancellationException cancellationException);

    /* synthetic */ boolean cancel(Throwable th2);

    @NotNull
    CancellationException getCancellationException();

    @NotNull
    Sequence<o1> getChildren();

    @NotNull
    et.a getOnJoin();

    o1 getParent();

    @NotNull
    y0 invokeOnCompletion(@NotNull Function1<? super Throwable, Unit> function1);

    @NotNull
    y0 invokeOnCompletion(boolean z10, boolean z11, @NotNull Function1<? super Throwable, Unit> function1);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    Object join(@NotNull cs.a<? super Unit> aVar);

    @NotNull
    o1 plus(@NotNull o1 o1Var);

    boolean start();
}
