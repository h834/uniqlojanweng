package h5;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkDatabaseMigrations.kt */
/* loaded from: classes.dex */
public final class f extends o4.a {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final f f15479c = new f();

    public f() {
        super(12, 13);
    }

    @Override // o4.a
    public final void a(@NotNull s4.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.n("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db2.n("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
