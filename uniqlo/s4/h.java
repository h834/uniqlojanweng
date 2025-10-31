package s4;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FrameworkSQLiteStatement.kt */
/* loaded from: classes.dex */
public final class h extends g implements r4.f {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final SQLiteStatement f30464b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f30464b = delegate;
    }

    @Override // r4.f
    public final long C0() {
        return this.f30464b.executeInsert();
    }

    @Override // r4.f
    public final int r() {
        return this.f30464b.executeUpdateDelete();
    }
}
