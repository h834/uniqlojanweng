package r4;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.Closeable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import org.jetbrains.annotations.NotNull;

/* compiled from: SupportSQLiteOpenHelper.kt */
/* loaded from: classes.dex */
public interface c extends Closeable {

    /* compiled from: SupportSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f29005a;

        public a(int i10) {
            this.f29005a = i10;
        }

        public static void a(String str) {
            int i10;
            boolean z10;
            boolean z11 = true;
            if (!n.j(str, ":memory:", true)) {
                int length = str.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length) {
                    if (!z12) {
                        i10 = i11;
                    } else {
                        i10 = length;
                    }
                    if (Intrinsics.f(str.charAt(i10), 32) <= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z12) {
                        if (!z10) {
                            z12 = true;
                        } else {
                            i11++;
                        }
                    } else if (!z10) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (str.subSequence(i11, length + 1).toString().length() != 0) {
                    z11 = false;
                }
                if (!z11) {
                    Log.w("SupportSQLite", "deleting the database file: ".concat(str));
                    try {
                        File file = new File(str);
                        Intrinsics.checkNotNullParameter(file, "file");
                        SQLiteDatabase.deleteDatabase(file);
                    } catch (Exception e10) {
                        Log.w("SupportSQLite", "delete failed: ", e10);
                    }
                }
            }
        }

        public abstract void b(@NotNull s4.c cVar);

        public abstract void c(@NotNull s4.c cVar);

        public abstract void d(@NotNull s4.c cVar, int i10, int i11);

        public abstract void e(@NotNull s4.c cVar);

        public abstract void f(@NotNull s4.c cVar, int i10, int i11);
    }

    /* compiled from: SupportSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f29006a;

        /* renamed from: b, reason: collision with root package name */
        public final String f29007b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final a f29008c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f29009d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f29010e;

        public b(@NotNull Context context, String str, @NotNull a callback, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f29006a = context;
            this.f29007b = str;
            this.f29008c = callback;
            this.f29009d = z10;
            this.f29010e = z11;
        }
    }

    /* compiled from: SupportSQLiteOpenHelper.kt */
    /* renamed from: r4.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0399c {
        @NotNull
        c a(@NotNull b bVar);
    }

    @NotNull
    r4.b S();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);
}
