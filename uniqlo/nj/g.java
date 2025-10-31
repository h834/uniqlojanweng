package nj;

import android.content.Context;
import androidx.work.WorkerParameters;
import g5.v;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xd.o0;

/* compiled from: FcmWorker.kt */
/* loaded from: classes2.dex */
public final class g extends v {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<Class<? extends androidx.work.d>, wr.a<a>> f24444b;

    public g(@NotNull o0 workerFactories) {
        Intrinsics.checkNotNullParameter(workerFactories, "workerFactories");
        this.f24444b = workerFactories;
    }

    @Override // g5.v
    @NotNull
    public final androidx.work.d a(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters) {
        Object obj;
        wr.a aVar;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        Iterator<T> it = this.f24444b.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (Class.forName(workerClassName).isAssignableFrom((Class) ((Map.Entry) obj).getKey())) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null && (aVar = (wr.a) entry.getValue()) != null) {
            return ((a) aVar.get()).a(appContext, workerParameters);
        }
        throw new IllegalArgumentException(a0.a.k("unknown worker class name: ", workerClassName));
    }
}
