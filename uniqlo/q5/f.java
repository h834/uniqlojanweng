package q5;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EnqueueUtils.kt */
/* loaded from: classes.dex */
public final class f {
    public static final void a(@NotNull WorkDatabase workDatabase, @NotNull androidx.work.a configuration, @NotNull h5.y continuation) {
        int i10;
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        ArrayList f10 = zr.p.f(continuation);
        int i11 = 0;
        while (!f10.isEmpty()) {
            Intrinsics.checkNotNullParameter(f10, "<this>");
            if (!f10.isEmpty()) {
                h5.y yVar = (h5.y) f10.remove(zr.p.d(f10));
                List<? extends g5.t> list = yVar.f15565e;
                Intrinsics.checkNotNullExpressionValue(list, "current.work");
                List<? extends g5.t> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i10 = 0;
                } else {
                    Iterator<T> it = list2.iterator();
                    i10 = 0;
                    while (it.hasNext()) {
                        if (((g5.t) it.next()).f14621b.f27077j.a() && (i10 = i10 + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                i11 += i10;
                List<h5.y> list3 = yVar.f15568p;
                if (list3 != null) {
                    f10.addAll(list3);
                }
            } else {
                throw new NoSuchElementException("List is empty.");
            }
        }
        if (i11 == 0) {
            return;
        }
        int y10 = workDatabase.u().y();
        int i12 = configuration.f5984i;
        if (y10 + i11 <= i12) {
        } else {
            throw new IllegalArgumentException(a0.f.k(androidx.activity.b.j("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", i12, ";\nalready enqueued count: ", y10, ";\ncurrent enqueue operation count: "), i11, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
        }
    }
}
