package h5;

import kotlin.jvm.internal.Intrinsics;
import n4.o;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkDatabase.kt */
/* loaded from: classes.dex */
public final class b extends o.b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g5.b f15473a;

    public b(@NotNull a7.g clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.f15473a = clock;
    }

    @Override // n4.o.b
    public final void a(@NotNull s4.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.i();
        try {
            db2.n("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (this.f15473a.d() - a0.f15472a) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            db2.K();
        } finally {
            db2.X();
        }
    }
}
