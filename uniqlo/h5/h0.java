package h5;

import androidx.annotation.NonNull;

/* compiled from: WorkDatabase_AutoMigration_18_19_Impl.java */
/* loaded from: classes.dex */
public final class h0 extends o4.a {
    public h0() {
        super(18, 19);
    }

    @Override // o4.a
    public final void a(@NonNull s4.c cVar) {
        cVar.n("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
