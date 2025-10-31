package p4;

import android.database.Cursor;
import kotlin.jvm.internal.Intrinsics;
import n4.o;
import n4.q;
import org.jetbrains.annotations.NotNull;

/* compiled from: DBUtil.kt */
/* loaded from: classes.dex */
public final class b {
    @NotNull
    public static final Cursor a(@NotNull o db2, @NotNull q sqLiteQuery) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(sqLiteQuery, "sqLiteQuery");
        return db2.l(sqLiteQuery, null);
    }
}
