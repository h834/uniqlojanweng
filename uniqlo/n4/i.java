package n4;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.d0;
import zr.i0;
import zr.n0;
import zr.z;

/* compiled from: InvalidationTracker.kt */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public static final String[] f23998n = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f23999a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f24000b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, Set<String>> f24001c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f24002d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String[] f24003e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f24004f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f24005g;
    public volatile r4.f h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final b f24006i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final p.b<c, d> f24007j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final Object f24008k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final Object f24009l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final j f24010m;

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static String a(@NotNull String tableName, @NotNull String triggerType) {
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }
    }

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final long[] f24011a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final boolean[] f24012b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final int[] f24013c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f24014d;

        public b(int i10) {
            this.f24011a = new long[i10];
            this.f24012b = new boolean[i10];
            this.f24013c = new int[i10];
        }

        public final int[] a() {
            boolean z10;
            synchronized (this) {
                if (!this.f24014d) {
                    return null;
                }
                long[] jArr = this.f24011a;
                int length = jArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    int i13 = 1;
                    if (jArr[i10] > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean[] zArr = this.f24012b;
                    if (z10 != zArr[i11]) {
                        int[] iArr = this.f24013c;
                        if (!z10) {
                            i13 = 2;
                        }
                        iArr[i11] = i13;
                    } else {
                        this.f24013c[i11] = 0;
                    }
                    zArr[i11] = z10;
                    i10++;
                    i11 = i12;
                }
                this.f24014d = false;
                return (int[]) this.f24013c.clone();
            }
        }
    }

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String[] f24015a;

        public c(@NotNull String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            this.f24015a = tables;
        }

        public abstract void a(@NotNull Set<String> set);
    }

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final c f24016a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final int[] f24017b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String[] f24018c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final Set<String> f24019d;

        public d(@NotNull c observer, @NotNull int[] tableIds, @NotNull String[] tableNames) {
            boolean z10;
            Set<String> set;
            Intrinsics.checkNotNullParameter(observer, "observer");
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            Intrinsics.checkNotNullParameter(tableNames, "tableNames");
            this.f24016a = observer;
            this.f24017b = tableIds;
            this.f24018c = tableNames;
            if (tableNames.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                set = n0.b(tableNames[0]);
            } else {
                set = d0.f39238a;
            }
            this.f24019d = set;
            if (tableIds.length == tableNames.length) {
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        }

        public final void a(@NotNull Set<Integer> invalidatedTablesIds) {
            Set<String> set;
            Intrinsics.checkNotNullParameter(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.f24017b;
            int length = iArr.length;
            if (length != 0) {
                int i10 = 0;
                if (length != 1) {
                    as.h hVar = new as.h();
                    int length2 = iArr.length;
                    int i11 = 0;
                    while (i10 < length2) {
                        int i12 = i11 + 1;
                        if (invalidatedTablesIds.contains(Integer.valueOf(iArr[i10]))) {
                            hVar.add(this.f24018c[i11]);
                        }
                        i10++;
                        i11 = i12;
                    }
                    set = n0.a(hVar);
                } else if (invalidatedTablesIds.contains(Integer.valueOf(iArr[0]))) {
                    set = this.f24019d;
                } else {
                    set = d0.f39238a;
                }
            } else {
                set = d0.f39238a;
            }
            if (!set.isEmpty()) {
                this.f24016a.a(set);
            }
        }

        public final void b(@NotNull String[] tables) {
            Set<String> set;
            Intrinsics.checkNotNullParameter(tables, "tables");
            String[] strArr = this.f24018c;
            int length = strArr.length;
            if (length != 0) {
                boolean z10 = false;
                if (length != 1) {
                    as.h hVar = new as.h();
                    for (String str : tables) {
                        for (String str2 : strArr) {
                            if (kotlin.text.n.j(str2, str, true)) {
                                hVar.add(str2);
                            }
                        }
                    }
                    set = n0.a(hVar);
                } else {
                    int length2 = tables.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            break;
                        }
                        if (kotlin.text.n.j(tables[i10], strArr[0], true)) {
                            z10 = true;
                            break;
                        }
                        i10++;
                    }
                    if (z10) {
                        set = this.f24019d;
                    } else {
                        set = d0.f39238a;
                    }
                }
            } else {
                set = d0.f39238a;
            }
            if (!set.isEmpty()) {
                this.f24016a.a(set);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(@NotNull o database, @NotNull HashMap shadowTablesMap, @NotNull HashMap viewTables, @NotNull String... tableNames) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f23999a = database;
        this.f24000b = shadowTablesMap;
        this.f24001c = viewTables;
        this.f24004f = new AtomicBoolean(false);
        this.f24006i = new b(tableNames.length);
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullExpressionValue(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.f24007j = new p.b<>();
        this.f24008k = new Object();
        this.f24009l = new Object();
        this.f24002d = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = tableNames[i10];
            Locale locale = Locale.US;
            String k10 = a2.p.k(locale, "US", str2, locale, "this as java.lang.String).toLowerCase(locale)");
            this.f24002d.put(k10, Integer.valueOf(i10));
            String str3 = this.f24000b.get(tableNames[i10]);
            if (str3 != null) {
                str = a2.p.k(locale, "US", str3, locale, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                k10 = str;
            }
            strArr[i10] = k10;
        }
        this.f24003e = strArr;
        for (Map.Entry<String, String> entry : this.f24000b.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            String k11 = a2.p.k(locale2, "US", value, locale2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f24002d.containsKey(k11)) {
                String k12 = a2.p.k(locale2, "US", entry.getKey(), locale2, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f24002d;
                Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
                Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
                if (linkedHashMap instanceof i0) {
                    obj = ((i0) linkedHashMap).i();
                } else {
                    Object obj2 = linkedHashMap.get(k11);
                    if (obj2 == null && !linkedHashMap.containsKey(k11)) {
                        throw new NoSuchElementException("Key " + ((Object) k11) + " is missing in the map.");
                    }
                    obj = obj2;
                }
                linkedHashMap.put(k12, obj);
            }
        }
        this.f24010m = new j(this);
    }

    public final void a(@NotNull c observer) {
        d h;
        boolean z10;
        Intrinsics.checkNotNullParameter(observer, "observer");
        String[] strArr = observer.f24015a;
        as.h hVar = new as.h();
        for (String str : strArr) {
            Locale US = Locale.US;
            String k10 = a2.p.k(US, "US", str, US, "this as java.lang.String).toLowerCase(locale)");
            Map<String, Set<String>> map = this.f24001c;
            if (map.containsKey(k10)) {
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String lowerCase = str.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                Set<String> set = map.get(lowerCase);
                Intrinsics.c(set);
                hVar.addAll(set);
            } else {
                hVar.add(str);
            }
        }
        Object[] array = n0.a(hVar).toArray(new String[0]);
        Intrinsics.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr2 = (String[]) array;
        ArrayList arrayList = new ArrayList(strArr2.length);
        for (String str2 : strArr2) {
            LinkedHashMap linkedHashMap = this.f24002d;
            Locale US2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US2, "US");
            String lowerCase2 = str2.toLowerCase(US2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) linkedHashMap.get(lowerCase2);
            if (num != null) {
                arrayList.add(Integer.valueOf(num.intValue()));
            } else {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
        }
        int[] L = z.L(arrayList);
        d dVar = new d(observer, L, strArr2);
        synchronized (this.f24007j) {
            h = this.f24007j.h(observer, dVar);
        }
        if (h == null) {
            b bVar = this.f24006i;
            int[] tableIds = Arrays.copyOf(L, L.length);
            bVar.getClass();
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (bVar) {
                z10 = false;
                for (int i10 : tableIds) {
                    long[] jArr = bVar.f24011a;
                    long j10 = jArr[i10];
                    jArr[i10] = 1 + j10;
                    if (j10 == 0) {
                        z10 = true;
                        bVar.f24014d = true;
                    }
                }
                Unit unit = Unit.f21786a;
            }
            if (z10) {
                o oVar = this.f23999a;
                if (oVar.k()) {
                    d(oVar.g().S());
                }
            }
        }
    }

    public final boolean b() {
        if (!this.f23999a.k()) {
            return false;
        }
        if (!this.f24005g) {
            this.f23999a.g().S();
        }
        if (!this.f24005g) {
            Log.e("ROOM", "database is not initialized even though it is open");
            return false;
        }
        return true;
    }

    public final void c(r4.b bVar, int i10) {
        bVar.n("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f24003e[i10];
        String[] strArr = f23998n;
        for (int i11 = 0; i11 < 3; i11++) {
            String str2 = strArr[i11];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + a.a(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i10 + " AND invalidated = 0; END";
            Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            bVar.n(str3);
        }
    }

    public final void d(@NotNull r4.b database) {
        Intrinsics.checkNotNullParameter(database, "database");
        if (database.k0()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock readLock = this.f23999a.h.readLock();
            Intrinsics.checkNotNullExpressionValue(readLock, "readWriteLock.readLock()");
            readLock.lock();
            try {
                synchronized (this.f24008k) {
                    int[] a10 = this.f24006i.a();
                    if (a10 == null) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter(database, "database");
                    if (database.p0()) {
                        database.O();
                    } else {
                        database.i();
                    }
                    try {
                        int length = a10.length;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < length) {
                            int i12 = a10[i10];
                            int i13 = i11 + 1;
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    String str = this.f24003e[i11];
                                    String[] strArr = f23998n;
                                    for (int i14 = 0; i14 < 3; i14++) {
                                        String str2 = "DROP TRIGGER IF EXISTS " + a.a(str, strArr[i14]);
                                        Intrinsics.checkNotNullExpressionValue(str2, "StringBuilder().apply(builderAction).toString()");
                                        database.n(str2);
                                    }
                                }
                            } else {
                                c(database, i11);
                            }
                            i10++;
                            i11 = i13;
                        }
                        database.K();
                        database.X();
                        Unit unit = Unit.f21786a;
                    } catch (Throwable th2) {
                        database.X();
                        throw th2;
                    }
                }
            } finally {
                readLock.unlock();
            }
        } catch (SQLiteException e10) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
        } catch (IllegalStateException e11) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
        }
    }
}
