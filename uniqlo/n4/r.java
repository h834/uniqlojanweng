package n4;

import java.io.File;
import org.jetbrains.annotations.NotNull;

/* compiled from: SQLiteCopyOpenHelper.kt */
/* loaded from: classes.dex */
public final class r implements r4.c, c {

    /* renamed from: a, reason: collision with root package name */
    public b f24077a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f24078b;

    public final void C(boolean z10) {
        if (getDatabaseName() != null) {
            throw null;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // r4.c
    @NotNull
    public final r4.b S() {
        if (!this.f24078b) {
            C(true);
            this.f24078b = true;
        }
        throw null;
    }

    @Override // n4.c
    @NotNull
    public final r4.c a() {
        return null;
    }

    @Override // r4.c, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        throw null;
    }

    @Override // r4.c
    public final String getDatabaseName() {
        throw null;
    }

    public final void h(File file) {
        throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
    }

    @Override // r4.c
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        throw null;
    }
}
