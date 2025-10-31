package ye;

import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashlyticsWorkers.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f37512d = new a();

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f37513a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f37514b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f37515c;

    /* compiled from: CrashlyticsWorkers.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static String a() {
            return Thread.currentThread().getName();
        }
    }

    public f(@NotNull ExecutorService backgroundExecutorService, @NotNull ExecutorService blockingExecutorService) {
        Intrinsics.checkNotNullParameter(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.checkNotNullParameter(blockingExecutorService, "blockingExecutorService");
        this.f37513a = new b(backgroundExecutorService);
        this.f37514b = new b(backgroundExecutorService);
        Tasks.forResult(null);
        this.f37515c = new b(blockingExecutorService);
    }

    public static final void a() {
        boolean q10;
        f37512d.getClass();
        String threadName = a.a();
        Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
        q10 = r.q(threadName, "Firebase Background Thread #", false);
        if (!Boolean.valueOf(q10).booleanValue()) {
            String invoke = c.f37509a.invoke();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", invoke, null);
            }
        }
    }
}
