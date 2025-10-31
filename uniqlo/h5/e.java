package h5;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkDatabaseMigrations.kt */
/* loaded from: classes.dex */
public final class e extends o4.a {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final e f15477c = new e();

    public e() {
        super(11, 12);
    }

    @Override // o4.a
    public final void a(@NotNull s4.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.n("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
