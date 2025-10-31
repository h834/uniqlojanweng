package h5;

import androidx.annotation.NonNull;

/* compiled from: WorkDatabase_AutoMigration_17_18_Impl.java */
/* loaded from: classes.dex */
public final class g0 extends o4.a {
    public g0() {
        super(17, 18);
    }

    @Override // o4.a
    public final void a(@NonNull s4.c cVar) {
        cVar.n("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        cVar.n("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
