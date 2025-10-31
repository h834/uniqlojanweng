package n4;

import aj.t;
import android.database.Cursor;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import as.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n4.o;
import org.jetbrains.annotations.NotNull;
import r4.c;
import zr.b0;

/* compiled from: RoomOpenHelper.kt */
/* loaded from: classes.dex */
public final class p extends c.a {

    /* renamed from: b, reason: collision with root package name */
    public n4.b f24061b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f24062c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f24063d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f24064e;

    /* compiled from: RoomOpenHelper.kt */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f24065a = 20;

        public abstract void a(@NotNull s4.c cVar);

        @NotNull
        public abstract b b(@NotNull s4.c cVar);
    }

    /* compiled from: RoomOpenHelper.kt */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f24066a;

        /* renamed from: b, reason: collision with root package name */
        public final String f24067b;

        public b(String str, boolean z10) {
            this.f24066a = z10;
            this.f24067b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(@NotNull n4.b configuration, @NotNull WorkDatabase_Impl.a delegate) {
        super(delegate.f24065a);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter("7d73d21f1bd82c9e5268b6dcf9fde2cb", "identityHash");
        Intrinsics.checkNotNullParameter("3071c8717539de5d5353f4c8cd59a032", "legacyHash");
        this.f24061b = configuration;
        this.f24062c = delegate;
        this.f24063d = "7d73d21f1bd82c9e5268b6dcf9fde2cb";
        this.f24064e = "3071c8717539de5d5353f4c8cd59a032";
    }

    @Override // r4.c.a
    public final void b(@NotNull s4.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(db2, "db");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[ORIG_RETURN, RETURN] */
    @Override // r4.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(@NotNull s4.c db2) {
        boolean z10;
        List<? extends o.b> list;
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(db2, "db");
        Cursor C = db2.C("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            if (C.moveToFirst()) {
                if (C.getInt(0) == 0) {
                    z10 = true;
                    t.F(C, null);
                    a aVar = this.f24062c;
                    aVar.a(db2);
                    if (!z10) {
                        b b9 = aVar.b(db2);
                        if (!b9.f24066a) {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + b9.f24067b);
                        }
                    }
                    g(db2);
                    WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
                    list = workDatabase_Impl.f24039f;
                    if (list == null) {
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            workDatabase_Impl.f24039f.get(i10).getClass();
                            Intrinsics.checkNotNullParameter(db2, "db");
                        }
                        return;
                    }
                    return;
                }
            }
            z10 = false;
            t.F(C, null);
            a aVar2 = this.f24062c;
            aVar2.a(db2);
            if (!z10) {
            }
            g(db2);
            WorkDatabase_Impl workDatabase_Impl2 = WorkDatabase_Impl.this;
            list = workDatabase_Impl2.f24039f;
            if (list == null) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t.F(C, th2);
                throw th3;
            }
        }
    }

    @Override // r4.c.a
    public final void d(@NotNull s4.c db2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(db2, "db");
        f(db2, i10, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006c  */
    @Override // r4.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(@NotNull s4.c database) {
        boolean z10;
        i iVar;
        String str;
        Intrinsics.checkNotNullParameter(database, "db");
        Intrinsics.checkNotNullParameter(database, "db");
        Intrinsics.checkNotNullParameter(database, "db");
        Cursor C = database.C("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            if (C.moveToFirst()) {
                if (C.getInt(0) != 0) {
                    z10 = true;
                    t.F(C, null);
                    if (!z10) {
                        Cursor R = database.R(new r4.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                        try {
                            if (R.moveToFirst()) {
                                str = R.getString(0);
                            } else {
                                str = null;
                            }
                            t.F(R, null);
                            String str2 = this.f24063d;
                            if (!Intrinsics.a(str2, str) && !Intrinsics.a(this.f24064e, str)) {
                                throw new IllegalStateException(a0.a.l("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", str2, ", found: ", str));
                            }
                        } finally {
                        }
                    } else {
                        b b9 = this.f24062c.b(database);
                        if (b9.f24066a) {
                            g(database);
                        } else {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + b9.f24067b);
                        }
                    }
                    WorkDatabase_Impl.a aVar = (WorkDatabase_Impl.a) this.f24062c;
                    WorkDatabase_Impl.this.f24034a = database;
                    database.n("PRAGMA foreign_keys = ON");
                    WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
                    workDatabase_Impl.getClass();
                    Intrinsics.checkNotNullParameter(database, "db");
                    iVar = workDatabase_Impl.f24037d;
                    iVar.getClass();
                    Intrinsics.checkNotNullParameter(database, "database");
                    synchronized (iVar.f24009l) {
                        if (iVar.f24005g) {
                            Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                        } else {
                            database.n("PRAGMA temp_store = MEMORY;");
                            database.n("PRAGMA recursive_triggers='ON';");
                            database.n("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                            iVar.d(database);
                            iVar.h = database.s("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                            iVar.f24005g = true;
                            Unit unit = Unit.f21786a;
                        }
                    }
                    List<? extends o.b> list = WorkDatabase_Impl.this.f24039f;
                    if (list != null) {
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            WorkDatabase_Impl.this.f24039f.get(i10).a(database);
                        }
                    }
                    this.f24061b = null;
                    return;
                }
            }
            z10 = false;
            t.F(C, null);
            if (!z10) {
            }
            WorkDatabase_Impl.a aVar2 = (WorkDatabase_Impl.a) this.f24062c;
            WorkDatabase_Impl.this.f24034a = database;
            database.n("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl workDatabase_Impl2 = WorkDatabase_Impl.this;
            workDatabase_Impl2.getClass();
            Intrinsics.checkNotNullParameter(database, "db");
            iVar = workDatabase_Impl2.f24037d;
            iVar.getClass();
            Intrinsics.checkNotNullParameter(database, "database");
            synchronized (iVar.f24009l) {
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x006f, code lost:
    
        if (r9 <= r19) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x007d, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x007b, code lost:
    
        if (r8 < r12) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01aa A[ORIG_RETURN, RETURN] */
    @Override // r4.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(@NotNull s4.c db2, int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        Iterable iterable;
        Set keySet;
        boolean z13;
        boolean z14;
        Intrinsics.checkNotNullParameter(db2, "db");
        n4.b bVar = this.f24061b;
        a aVar = this.f24062c;
        if (bVar != null) {
            o.d dVar = bVar.f23982d;
            dVar.getClass();
            if (i10 == i11) {
                iterable = b0.f39229a;
            } else {
                if (i11 > i10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                ArrayList arrayList = new ArrayList();
                int i12 = i10;
                do {
                    if (!z11 ? i12 > i11 : i12 < i11) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        TreeMap treeMap = (TreeMap) dVar.f24060a.get(Integer.valueOf(i12));
                        if (treeMap == null) {
                            break;
                        }
                        if (z11) {
                            keySet = treeMap.descendingKeySet();
                        } else {
                            keySet = treeMap.keySet();
                        }
                        Iterator it = keySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Integer targetVersion = (Integer) it.next();
                                if (z11) {
                                    int i13 = i12 + 1;
                                    Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                                    int intValue = targetVersion.intValue();
                                    if (i13 <= intValue) {
                                    }
                                    z14 = false;
                                } else {
                                    Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                                    int intValue2 = targetVersion.intValue();
                                    if (i11 <= intValue2) {
                                    }
                                    z14 = false;
                                }
                                if (z14) {
                                    Object obj = treeMap.get(targetVersion);
                                    Intrinsics.c(obj);
                                    arrayList.add(obj);
                                    i12 = targetVersion.intValue();
                                    z13 = true;
                                    break;
                                }
                            } else {
                                z13 = false;
                                break;
                            }
                        }
                    } else {
                        iterable = arrayList;
                        break;
                    }
                } while (z13);
                iterable = null;
            }
            if (iterable != null) {
                ((WorkDatabase_Impl.a) aVar).getClass();
                Intrinsics.checkNotNullParameter(db2, "db");
                as.b bVar2 = new as.b();
                Cursor C = db2.C("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (C.moveToNext()) {
                    try {
                        bVar2.add(C.getString(0));
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            t.F(C, th2);
                            throw th3;
                        }
                    }
                }
                Unit unit = Unit.f21786a;
                t.F(C, null);
                ListIterator listIterator = zr.o.a(bVar2).listIterator(0);
                while (true) {
                    b.a aVar2 = (b.a) listIterator;
                    if (!aVar2.hasNext()) {
                        break;
                    }
                    String triggerName = (String) aVar2.next();
                    Intrinsics.checkNotNullExpressionValue(triggerName, "triggerName");
                    if (kotlin.text.n.p(triggerName, "room_fts_content_sync_")) {
                        db2.n("DROP TRIGGER IF EXISTS ".concat(triggerName));
                    }
                }
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((o4.a) it2.next()).a(db2);
                }
                b b9 = aVar.b(db2);
                if (b9.f24066a) {
                    g(db2);
                    z10 = true;
                    if (z10) {
                        n4.b bVar3 = this.f24061b;
                        if (bVar3 != null && !bVar3.a(i10, i11)) {
                            WorkDatabase_Impl.a aVar3 = (WorkDatabase_Impl.a) aVar;
                            aVar3.getClass();
                            db2.n("DROP TABLE IF EXISTS `Dependency`");
                            db2.n("DROP TABLE IF EXISTS `WorkSpec`");
                            db2.n("DROP TABLE IF EXISTS `WorkTag`");
                            db2.n("DROP TABLE IF EXISTS `SystemIdInfo`");
                            db2.n("DROP TABLE IF EXISTS `WorkName`");
                            db2.n("DROP TABLE IF EXISTS `WorkProgress`");
                            db2.n("DROP TABLE IF EXISTS `Preference`");
                            WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
                            List<? extends o.b> list = workDatabase_Impl.f24039f;
                            if (list != null) {
                                int size = list.size();
                                for (int i14 = 0; i14 < size; i14++) {
                                    workDatabase_Impl.f24039f.get(i14).getClass();
                                    Intrinsics.checkNotNullParameter(db2, "db");
                                }
                            }
                            aVar.a(db2);
                            return;
                        }
                        throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
                    }
                    return;
                }
                throw new IllegalStateException("Migration didn't properly handle: " + b9.f24067b);
            }
        }
        z10 = false;
        if (z10) {
        }
    }

    public final void g(s4.c cVar) {
        cVar.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        String hash = this.f24063d;
        Intrinsics.checkNotNullParameter(hash, "hash");
        cVar.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')");
    }
}
