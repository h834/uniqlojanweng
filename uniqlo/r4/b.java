package r4;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import org.jetbrains.annotations.NotNull;

/* compiled from: SupportSQLiteDatabase.kt */
/* loaded from: classes.dex */
public interface b extends Closeable {
    void K();

    void O();

    @NotNull
    Cursor R(@NotNull e eVar);

    void X();

    void i();

    boolean isOpen();

    boolean k0();

    void n(@NotNull String str);

    boolean p0();

    @NotNull
    f s(@NotNull String str);

    @NotNull
    Cursor t(@NotNull e eVar, CancellationSignal cancellationSignal);
}
