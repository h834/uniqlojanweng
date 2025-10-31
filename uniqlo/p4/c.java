package p4;

import a2.p;
import ag.x;
import aj.t;
import android.database.Cursor;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import kotlin.text.r;
import n4.h;
import org.jetbrains.annotations.NotNull;
import zr.l0;
import zr.n0;
import zr.o;
import zr.z;

/* compiled from: TableInfo.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f27021a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, a> f27022b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Set<b> f27023c;

    /* renamed from: d, reason: collision with root package name */
    public final Set<d> f27024d;

    /* compiled from: TableInfo.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f27025a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f27026b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f27027c;

        /* renamed from: d, reason: collision with root package name */
        public final int f27028d;

        /* renamed from: e, reason: collision with root package name */
        public final String f27029e;

        /* renamed from: f, reason: collision with root package name */
        public final int f27030f;

        /* renamed from: g, reason: collision with root package name */
        public final int f27031g;

        /* compiled from: TableInfo.kt */
        /* renamed from: p4.c$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0358a {
            public static boolean a(@NotNull String current, String str) {
                boolean z10;
                boolean z11;
                Intrinsics.checkNotNullParameter(current, "current");
                if (Intrinsics.a(current, str)) {
                    return true;
                }
                if (current.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i10 < current.length()) {
                            char charAt = current.charAt(i10);
                            int i13 = i12 + 1;
                            if (i12 == 0 && charAt != '(') {
                                break;
                            }
                            if (charAt == '(') {
                                i11++;
                            } else if (charAt == ')' && i11 - 1 == 0 && i12 != current.length() - 1) {
                                break;
                            }
                            i10++;
                            i12 = i13;
                        } else if (i11 == 0) {
                            z11 = true;
                        }
                    }
                }
                z11 = false;
                if (!z11) {
                    return false;
                }
                String substring = current.substring(1, current.length() - 1);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                return Intrinsics.a(r.S(substring).toString(), str);
            }
        }

        public a(int i10, int i11, @NotNull String name, @NotNull String type, String str, boolean z10) {
            int i12;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            this.f27025a = name;
            this.f27026b = type;
            this.f27027c = z10;
            this.f27028d = i10;
            this.f27029e = str;
            this.f27030f = i11;
            if (type != null) {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String upperCase = type.toUpperCase(US);
                Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
                if (r.q(upperCase, "INT", false)) {
                    i12 = 3;
                } else if (!r.q(upperCase, "CHAR", false) && !r.q(upperCase, "CLOB", false) && !r.q(upperCase, "TEXT", false)) {
                    if (!r.q(upperCase, "BLOB", false)) {
                        if (!r.q(upperCase, "REAL", false) && !r.q(upperCase, "FLOA", false) && !r.q(upperCase, "DOUB", false)) {
                            i12 = 1;
                        } else {
                            i12 = 4;
                        }
                    }
                } else {
                    i12 = 2;
                }
                this.f27031g = i12;
            }
            i12 = 5;
            this.f27031g = i12;
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
        
            r1 = true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f27028d != aVar.f27028d) {
                return false;
            }
            if (!Intrinsics.a(this.f27025a, aVar.f27025a) || this.f27027c != aVar.f27027c) {
                return false;
            }
            int i10 = aVar.f27030f;
            String str = aVar.f27029e;
            String str2 = this.f27029e;
            int i11 = this.f27030f;
            if (i11 == 1 && i10 == 2 && str2 != null && !C0358a.a(str2, str)) {
                return false;
            }
            if (i11 == 2 && i10 == 1 && str != null && !C0358a.a(str, str2)) {
                return false;
            }
            if (i11 != 0 && i11 == i10) {
                boolean z10 = str2 != null ? false : false;
                if (z10) {
                    return false;
                }
            }
            if (this.f27031g == aVar.f27031g) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i10;
            int hashCode = ((this.f27025a.hashCode() * 31) + this.f27031g) * 31;
            if (this.f27027c) {
                i10 = 1231;
            } else {
                i10 = 1237;
            }
            return ((hashCode + i10) * 31) + this.f27028d;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Column{name='");
            sb2.append(this.f27025a);
            sb2.append("', type='");
            sb2.append(this.f27026b);
            sb2.append("', affinity='");
            sb2.append(this.f27031g);
            sb2.append("', notNull=");
            sb2.append(this.f27027c);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f27028d);
            sb2.append(", defaultValue='");
            String str = this.f27029e;
            if (str == null) {
                str = "undefined";
            }
            return a0.a.n(sb2, str, "'}");
        }
    }

    /* compiled from: TableInfo.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f27032a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f27033b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f27034c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final List<String> f27035d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final List<String> f27036e;

        public b(@NotNull String referenceTable, @NotNull String onDelete, @NotNull String onUpdate, @NotNull List<String> columnNames, @NotNull List<String> referenceColumnNames) {
            Intrinsics.checkNotNullParameter(referenceTable, "referenceTable");
            Intrinsics.checkNotNullParameter(onDelete, "onDelete");
            Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
            Intrinsics.checkNotNullParameter(columnNames, "columnNames");
            Intrinsics.checkNotNullParameter(referenceColumnNames, "referenceColumnNames");
            this.f27032a = referenceTable;
            this.f27033b = onDelete;
            this.f27034c = onUpdate;
            this.f27035d = columnNames;
            this.f27036e = referenceColumnNames;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!Intrinsics.a(this.f27032a, bVar.f27032a) || !Intrinsics.a(this.f27033b, bVar.f27033b) || !Intrinsics.a(this.f27034c, bVar.f27034c) || !Intrinsics.a(this.f27035d, bVar.f27035d)) {
                return false;
            }
            return Intrinsics.a(this.f27036e, bVar.f27036e);
        }

        public final int hashCode() {
            return this.f27036e.hashCode() + p.c(this.f27035d, a0.a.d(this.f27034c, a0.a.d(this.f27033b, this.f27032a.hashCode() * 31, 31), 31), 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ForeignKey{referenceTable='");
            sb2.append(this.f27032a);
            sb2.append("', onDelete='");
            sb2.append(this.f27033b);
            sb2.append(" +', onUpdate='");
            sb2.append(this.f27034c);
            sb2.append("', columnNames=");
            sb2.append(this.f27035d);
            sb2.append(", referenceColumnNames=");
            return x.j(sb2, this.f27036e, '}');
        }
    }

    /* compiled from: TableInfo.kt */
    /* renamed from: p4.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0359c implements Comparable<C0359c> {

        /* renamed from: a, reason: collision with root package name */
        public final int f27037a;

        /* renamed from: b, reason: collision with root package name */
        public final int f27038b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f27039c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f27040d;

        public C0359c(@NotNull String from, int i10, int i11, @NotNull String to2) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to2, "to");
            this.f27037a = i10;
            this.f27038b = i11;
            this.f27039c = from;
            this.f27040d = to2;
        }

        @Override // java.lang.Comparable
        public final int compareTo(C0359c c0359c) {
            C0359c other = c0359c;
            Intrinsics.checkNotNullParameter(other, "other");
            int i10 = this.f27037a - other.f27037a;
            if (i10 == 0) {
                return this.f27038b - other.f27038b;
            }
            return i10;
        }
    }

    /* compiled from: TableInfo.kt */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f27041a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f27042b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final List<String> f27043c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final List<String> f27044d;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public d(@NotNull String name, boolean z10, @NotNull List<String> columns, @NotNull List<String> orders) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(columns, "columns");
            Intrinsics.checkNotNullParameter(orders, "orders");
            this.f27041a = name;
            this.f27042b = z10;
            this.f27043c = columns;
            this.f27044d = orders;
            List<String> list = orders;
            if (list.isEmpty()) {
                int size = columns.size();
                list = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    list.add(h.ASC.name());
                }
            }
            this.f27044d = (List) list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f27042b != dVar.f27042b || !Intrinsics.a(this.f27043c, dVar.f27043c) || !Intrinsics.a(this.f27044d, dVar.f27044d)) {
                return false;
            }
            String str = this.f27041a;
            boolean p10 = n.p(str, "index_");
            String str2 = dVar.f27041a;
            if (p10) {
                return n.p(str2, "index_");
            }
            return Intrinsics.a(str, str2);
        }

        public final int hashCode() {
            int hashCode;
            String str = this.f27041a;
            if (n.p(str, "index_")) {
                hashCode = -1184239155;
            } else {
                hashCode = str.hashCode();
            }
            return this.f27044d.hashCode() + p.c(this.f27043c, ((hashCode * 31) + (this.f27042b ? 1 : 0)) * 31, 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Index{name='");
            sb2.append(this.f27041a);
            sb2.append("', unique=");
            sb2.append(this.f27042b);
            sb2.append(", columns=");
            sb2.append(this.f27043c);
            sb2.append(", orders=");
            return androidx.activity.b.i(sb2, this.f27044d, "'}");
        }
    }

    public c(@NotNull String name, @NotNull Map columns, @NotNull AbstractSet foreignKeys, AbstractSet abstractSet) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(foreignKeys, "foreignKeys");
        this.f27021a = name;
        this.f27022b = columns;
        this.f27023c = foreignKeys;
        this.f27024d = abstractSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0325 A[Catch: all -> 0x0355, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0355, blocks: (B:49:0x0216, B:54:0x022f, B:55:0x0234, B:57:0x023a, B:60:0x0247, B:63:0x0255, B:90:0x030c, B:92:0x0325, B:101:0x0311, B:111:0x033b, B:112:0x033e, B:118:0x033f, B:65:0x026d, B:71:0x0290, B:72:0x029c, B:74:0x02a2, B:77:0x02a9, B:80:0x02be, B:88:0x02e2, B:107:0x0338), top: B:48:0x0216, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0320 A[SYNTHETIC] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final c a(@NotNull s4.c cVar, @NotNull String tableName) {
        Map map;
        boolean z10;
        as.h hVar;
        as.h hVar2;
        boolean z11;
        int i10;
        String str;
        int i11;
        int i12;
        Throwable th2;
        d dVar;
        String str2;
        boolean z12;
        s4.c database = cVar;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        StringBuilder sb2 = new StringBuilder("PRAGMA table_info(`");
        sb2.append(tableName);
        String str3 = "`)";
        sb2.append("`)");
        Cursor C = database.C(sb2.toString());
        try {
            String str4 = "name";
            if (C.getColumnCount() <= 0) {
                map = l0.d();
                t.F(C, null);
            } else {
                int columnIndex = C.getColumnIndex("name");
                int columnIndex2 = C.getColumnIndex("type");
                int columnIndex3 = C.getColumnIndex("notnull");
                int columnIndex4 = C.getColumnIndex("pk");
                int columnIndex5 = C.getColumnIndex("dflt_value");
                as.d builder = new as.d();
                while (C.moveToNext()) {
                    String name = C.getString(columnIndex);
                    String type = C.getString(columnIndex2);
                    if (C.getInt(columnIndex3) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i13 = C.getInt(columnIndex4);
                    String string = C.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    Intrinsics.checkNotNullExpressionValue(type, "type");
                    builder.put(name, new a(i13, 2, name, type, string, z10));
                    columnIndex = columnIndex;
                }
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.d();
                builder.u = true;
                if (builder.f6262q > 0) {
                    map = builder;
                } else {
                    map = as.d.f6253w;
                    Intrinsics.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
                }
                t.F(C, null);
            }
            C = database.C("PRAGMA foreign_key_list(`" + tableName + "`)");
            try {
                int columnIndex6 = C.getColumnIndex("id");
                int columnIndex7 = C.getColumnIndex("seq");
                int columnIndex8 = C.getColumnIndex("table");
                int columnIndex9 = C.getColumnIndex("on_delete");
                int columnIndex10 = C.getColumnIndex("on_update");
                int columnIndex11 = C.getColumnIndex("id");
                int columnIndex12 = C.getColumnIndex("seq");
                int columnIndex13 = C.getColumnIndex("from");
                int columnIndex14 = C.getColumnIndex("to");
                as.b bVar = new as.b();
                while (C.moveToNext()) {
                    String str5 = str4;
                    int i14 = C.getInt(columnIndex11);
                    int i15 = columnIndex11;
                    int i16 = C.getInt(columnIndex12);
                    int i17 = columnIndex12;
                    String string2 = C.getString(columnIndex13);
                    int i18 = columnIndex13;
                    Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(fromColumnIndex)");
                    String string3 = C.getString(columnIndex14);
                    Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(toColumnIndex)");
                    bVar.add(new C0359c(string2, i14, i16, string3));
                    map = map;
                    str4 = str5;
                    columnIndex11 = i15;
                    columnIndex12 = i17;
                    columnIndex13 = i18;
                    columnIndex14 = columnIndex14;
                }
                Map map2 = map;
                String str6 = str4;
                List F = z.F(o.a(bVar));
                C.moveToPosition(-1);
                as.h hVar3 = new as.h();
                while (C.moveToNext()) {
                    if (C.getInt(columnIndex7) == 0) {
                        int i19 = C.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : F) {
                            List list = F;
                            int i20 = columnIndex6;
                            if (((C0359c) obj).f27037a == i19) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                arrayList3.add(obj);
                            }
                            F = list;
                            columnIndex6 = i20;
                        }
                        List list2 = F;
                        int i21 = columnIndex6;
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            C0359c c0359c = (C0359c) it.next();
                            arrayList.add(c0359c.f27039c);
                            arrayList2.add(c0359c.f27040d);
                        }
                        String string4 = C.getString(columnIndex8);
                        Intrinsics.checkNotNullExpressionValue(string4, "cursor.getString(tableColumnIndex)");
                        String string5 = C.getString(columnIndex9);
                        Intrinsics.checkNotNullExpressionValue(string5, "cursor.getString(onDeleteColumnIndex)");
                        String string6 = C.getString(columnIndex10);
                        Intrinsics.checkNotNullExpressionValue(string6, "cursor.getString(onUpdateColumnIndex)");
                        hVar3.add(new b(string4, string5, string6, arrayList, arrayList2));
                        F = list2;
                        columnIndex6 = i21;
                    }
                }
                as.h a10 = n0.a(hVar3);
                t.F(C, null);
                C = database.C("PRAGMA index_list(`" + tableName + "`)");
                String str7 = str6;
                try {
                    int columnIndex15 = C.getColumnIndex(str7);
                    int columnIndex16 = C.getColumnIndex("origin");
                    int columnIndex17 = C.getColumnIndex("unique");
                    if (columnIndex15 != -1 && columnIndex16 != -1 && columnIndex17 != -1) {
                        as.h hVar4 = new as.h();
                        while (C.moveToNext()) {
                            if (Intrinsics.a("c", C.getString(columnIndex16))) {
                                String string7 = C.getString(columnIndex15);
                                if (C.getInt(columnIndex17) == 1) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                Intrinsics.checkNotNullExpressionValue(string7, str7);
                                C = database.C("PRAGMA index_xinfo(`" + string7 + str3);
                                try {
                                    int columnIndex18 = C.getColumnIndex("seqno");
                                    int columnIndex19 = C.getColumnIndex("cid");
                                    int columnIndex20 = C.getColumnIndex(str7);
                                    int columnIndex21 = C.getColumnIndex("desc");
                                    String str8 = str7;
                                    if (columnIndex18 != -1 && columnIndex19 != -1 && columnIndex20 != -1 && columnIndex21 != -1) {
                                        TreeMap treeMap = new TreeMap();
                                        i10 = columnIndex15;
                                        TreeMap treeMap2 = new TreeMap();
                                        while (C.moveToNext()) {
                                            if (C.getInt(columnIndex19) >= 0) {
                                                int i22 = C.getInt(columnIndex18);
                                                String str9 = str3;
                                                String columnName = C.getString(columnIndex20);
                                                if (C.getInt(columnIndex21) > 0) {
                                                    str2 = "DESC";
                                                } else {
                                                    str2 = "ASC";
                                                }
                                                int i23 = columnIndex21;
                                                String str10 = str2;
                                                int i24 = columnIndex16;
                                                Integer valueOf = Integer.valueOf(i22);
                                                Intrinsics.checkNotNullExpressionValue(columnName, "columnName");
                                                treeMap.put(valueOf, columnName);
                                                treeMap2.put(Integer.valueOf(i22), str10);
                                                str3 = str9;
                                                columnIndex16 = i24;
                                                columnIndex21 = i23;
                                                columnIndex17 = columnIndex17;
                                            }
                                        }
                                        str = str3;
                                        i11 = columnIndex16;
                                        i12 = columnIndex17;
                                        Collection values = treeMap.values();
                                        Intrinsics.checkNotNullExpressionValue(values, "columnsMap.values");
                                        List M = z.M(values);
                                        Collection values2 = treeMap2.values();
                                        Intrinsics.checkNotNullExpressionValue(values2, "ordersMap.values");
                                        dVar = new d(string7, z11, M, z.M(values2));
                                        t.F(C, null);
                                        th2 = null;
                                        if (dVar != null) {
                                            t.F(C, th2);
                                            hVar2 = null;
                                            break;
                                        }
                                        hVar4.add(dVar);
                                        database = cVar;
                                        str7 = str8;
                                        columnIndex15 = i10;
                                        str3 = str;
                                        columnIndex16 = i11;
                                        columnIndex17 = i12;
                                    }
                                    i10 = columnIndex15;
                                    str = str3;
                                    i11 = columnIndex16;
                                    i12 = columnIndex17;
                                    th2 = null;
                                    t.F(C, null);
                                    dVar = null;
                                    if (dVar != null) {
                                    }
                                } finally {
                                }
                            }
                        }
                        hVar = n0.a(hVar4);
                        t.F(C, null);
                        hVar2 = hVar;
                        return new c(tableName, map2, a10, hVar2);
                    }
                    hVar = null;
                    t.F(C, null);
                    hVar2 = hVar;
                    return new c(tableName, map2, a10, hVar2);
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!Intrinsics.a(this.f27021a, cVar.f27021a) || !Intrinsics.a(this.f27022b, cVar.f27022b) || !Intrinsics.a(this.f27023c, cVar.f27023c)) {
            return false;
        }
        Set<d> set2 = this.f27024d;
        if (set2 == null || (set = cVar.f27024d) == null) {
            return true;
        }
        return Intrinsics.a(set2, set);
    }

    public final int hashCode() {
        return this.f27023c.hashCode() + ((this.f27022b.hashCode() + (this.f27021a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "TableInfo{name='" + this.f27021a + "', columns=" + this.f27022b + ", foreignKeys=" + this.f27023c + ", indices=" + this.f27024d + '}';
    }
}
