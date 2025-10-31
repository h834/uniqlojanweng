package s4;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import r4.c;
import s4.d;

/* compiled from: FrameworkSQLiteOpenHelper.kt */
/* loaded from: classes.dex */
public final class d implements r4.c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f30441a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30442b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final c.a f30443c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f30444d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f30445e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d<b> f30446f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f30447i;

    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public s4.c f30448a = null;
    }

    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class b extends SQLiteOpenHelper {

        /* renamed from: p, reason: collision with root package name */
        public static final /* synthetic */ int f30449p = 0;

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f30450a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final a f30451b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final c.a f30452c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f30453d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f30454e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final t4.a f30455f;

        /* renamed from: i, reason: collision with root package name */
        public boolean f30456i;

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        /* loaded from: classes.dex */
        public static final class a extends RuntimeException {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            public final EnumC0424b f30457a;

            /* renamed from: b, reason: collision with root package name */
            @NotNull
            public final Throwable f30458b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull EnumC0424b callbackName, @NotNull Throwable cause) {
                super(cause);
                Intrinsics.checkNotNullParameter(callbackName, "callbackName");
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.f30457a = callbackName;
                this.f30458b = cause;
            }

            @Override // java.lang.Throwable
            @NotNull
            public final Throwable getCause() {
                return this.f30458b;
            }
        }

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        /* renamed from: s4.d$b$b, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public enum EnumC0424b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        /* loaded from: classes.dex */
        public static final class c {
            @NotNull
            public static s4.c a(@NotNull a refHolder, @NotNull SQLiteDatabase sqLiteDatabase) {
                Intrinsics.checkNotNullParameter(refHolder, "refHolder");
                Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
                s4.c cVar = refHolder.f30448a;
                if (cVar != null) {
                    Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
                    if (Intrinsics.a(cVar.f30438a, sqLiteDatabase)) {
                        return cVar;
                    }
                }
                s4.c cVar2 = new s4.c(sqLiteDatabase);
                refHolder.f30448a = cVar2;
                return cVar2;
            }
        }

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        /* renamed from: s4.d$b$d, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public /* synthetic */ class C0425d {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f30459a;

            static {
                int[] iArr = new int[EnumC0424b.values().length];
                try {
                    iArr[EnumC0424b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0424b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC0424b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC0424b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC0424b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f30459a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Context context, String str, @NotNull final a dbRef, @NotNull final c.a callback, boolean z10) {
            super(context, str, null, callback.f29005a, new DatabaseErrorHandler() { // from class: s4.e
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase dbObj) {
                    c.a callback2 = c.a.this;
                    Intrinsics.checkNotNullParameter(callback2, "$callback");
                    d.a dbRef2 = dbRef;
                    Intrinsics.checkNotNullParameter(dbRef2, "$dbRef");
                    int i10 = d.b.f30449p;
                    Intrinsics.checkNotNullExpressionValue(dbObj, "dbObj");
                    c db2 = d.b.c.a(dbRef2, dbObj);
                    callback2.getClass();
                    Intrinsics.checkNotNullParameter(db2, "db");
                    Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + db2 + ".path");
                    if (!db2.isOpen()) {
                        String h = db2.h();
                        if (h != null) {
                            c.a.a(h);
                            return;
                        }
                        return;
                    }
                    List<Pair<String, String>> list = null;
                    try {
                        try {
                            list = db2.f30439b;
                        } catch (SQLiteException unused) {
                        }
                        try {
                            db2.close();
                        } catch (IOException unused2) {
                        }
                    } finally {
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                Intrinsics.checkNotNullExpressionValue(obj, "p.second");
                                c.a.a((String) obj);
                            }
                        } else {
                            String h10 = db2.h();
                            if (h10 != null) {
                                c.a.a(h10);
                            }
                        }
                    }
                }
            });
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dbRef, "dbRef");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f30450a = context;
            this.f30451b = dbRef;
            this.f30452c = callback;
            this.f30453d = z10;
            if (str == null) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
            }
            File cacheDir = context.getCacheDir();
            Intrinsics.checkNotNullExpressionValue(cacheDir, "context.cacheDir");
            this.f30455f = new t4.a(str, cacheDir, false);
        }

        public final SQLiteDatabase C(boolean z10) {
            if (z10) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                Intrinsics.checkNotNullExpressionValue(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = getReadableDatabase();
            Intrinsics.checkNotNullExpressionValue(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        public final SQLiteDatabase M(boolean z10) {
            File parentFile;
            String databaseName = getDatabaseName();
            Context context = this.f30450a;
            if (databaseName != null && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return C(z10);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return C(z10);
                } catch (Throwable th2) {
                    super.close();
                    if (th2 instanceof a) {
                        a aVar = th2;
                        int i10 = C0425d.f30459a[aVar.f30457a.ordinal()];
                        Throwable th3 = aVar.f30458b;
                        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                            if (!(th3 instanceof SQLiteException)) {
                                throw th3;
                            }
                        } else {
                            throw th3;
                        }
                    } else if (th2 instanceof SQLiteException) {
                        if (databaseName == null || !this.f30453d) {
                            throw th2;
                        }
                    } else {
                        throw th2;
                    }
                    context.deleteDatabase(databaseName);
                    try {
                        return C(z10);
                    } catch (a e10) {
                        throw e10.f30458b;
                    }
                }
            }
        }

        @NotNull
        public final r4.b a(boolean z10) {
            boolean z11;
            t4.a aVar = this.f30455f;
            try {
                if (!this.f30456i && getDatabaseName() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                aVar.a(z11);
                this.f30454e = false;
                SQLiteDatabase M = M(z10);
                if (this.f30454e) {
                    close();
                    return a(z10);
                }
                return h(M);
            } finally {
                aVar.b();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final void close() {
            t4.a aVar = this.f30455f;
            try {
                aVar.a(aVar.f31529a);
                super.close();
                this.f30451b.f30448a = null;
                this.f30456i = false;
            } finally {
                aVar.b();
            }
        }

        @NotNull
        public final s4.c h(@NotNull SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            return c.a(this.f30451b, sqLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(@NotNull SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            try {
                this.f30452c.b(h(db2));
            } catch (Throwable th2) {
                throw new a(EnumC0424b.ON_CONFIGURE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(@NotNull SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f30452c.c(h(sqLiteDatabase));
            } catch (Throwable th2) {
                throw new a(EnumC0424b.ON_CREATE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(@NotNull SQLiteDatabase db2, int i10, int i11) {
            Intrinsics.checkNotNullParameter(db2, "db");
            this.f30454e = true;
            try {
                this.f30452c.d(h(db2), i10, i11);
            } catch (Throwable th2) {
                throw new a(EnumC0424b.ON_DOWNGRADE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(@NotNull SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            if (!this.f30454e) {
                try {
                    this.f30452c.e(h(db2));
                } catch (Throwable th2) {
                    throw new a(EnumC0424b.ON_OPEN, th2);
                }
            }
            this.f30456i = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(@NotNull SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            this.f30454e = true;
            try {
                this.f30452c.f(h(sqLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new a(EnumC0424b.ON_UPGRADE, th2);
            }
        }
    }

    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class c extends j implements Function0<b> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            b sQLiteOpenHelper;
            d dVar = d.this;
            if (dVar.f30442b != null && dVar.f30444d) {
                Context context = dVar.f30441a;
                Intrinsics.checkNotNullParameter(context, "context");
                File noBackupFilesDir = context.getNoBackupFilesDir();
                Intrinsics.checkNotNullExpressionValue(noBackupFilesDir, "context.noBackupFilesDir");
                sQLiteOpenHelper = new b(dVar.f30441a, new File(noBackupFilesDir, dVar.f30442b).getAbsolutePath(), new a(), dVar.f30443c, dVar.f30445e);
            } else {
                sQLiteOpenHelper = new b(dVar.f30441a, dVar.f30442b, new a(), dVar.f30443c, dVar.f30445e);
            }
            boolean z10 = dVar.f30447i;
            Intrinsics.checkNotNullParameter(sQLiteOpenHelper, "sQLiteOpenHelper");
            sQLiteOpenHelper.setWriteAheadLoggingEnabled(z10);
            return sQLiteOpenHelper;
        }
    }

    public d(@NotNull Context context, String str, @NotNull c.a callback, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f30441a = context;
        this.f30442b = str;
        this.f30443c = callback;
        this.f30444d = z10;
        this.f30445e = z11;
        this.f30446f = yr.e.a(new c());
    }

    @Override // r4.c
    @NotNull
    public final r4.b S() {
        return this.f30446f.getValue().a(true);
    }

    @Override // r4.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        yr.d<b> dVar = this.f30446f;
        if (dVar.b()) {
            dVar.getValue().close();
        }
    }

    @Override // r4.c
    public final String getDatabaseName() {
        return this.f30442b;
    }

    @Override // r4.c
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        yr.d<b> dVar = this.f30446f;
        if (dVar.b()) {
            b sQLiteOpenHelper = dVar.getValue();
            Intrinsics.checkNotNullParameter(sQLiteOpenHelper, "sQLiteOpenHelper");
            sQLiteOpenHelper.setWriteAheadLoggingEnabled(z10);
        }
        this.f30447i = z10;
    }
}
