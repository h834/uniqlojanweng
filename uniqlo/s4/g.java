package s4;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FrameworkSQLiteProgram.kt */
/* loaded from: classes.dex */
public class g implements r4.d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SQLiteProgram f30463a;

    public g(@NotNull SQLiteProgram delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f30463a = delegate;
    }

    @Override // r4.d
    public final void J(int i10, long j10) {
        this.f30463a.bindLong(i10, j10);
    }

    @Override // r4.d
    public final void V(@NotNull byte[] value, int i10) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f30463a.bindBlob(i10, value);
    }

    @Override // r4.d
    public final void c0(double d5, int i10) {
        this.f30463a.bindDouble(i10, d5);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f30463a.close();
    }

    @Override // r4.d
    public final void f0(int i10) {
        this.f30463a.bindNull(i10);
    }

    @Override // r4.d
    public final void o(int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f30463a.bindString(i10, value);
    }
}
