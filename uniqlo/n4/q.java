package n4;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoomSQLiteQuery.kt */
/* loaded from: classes.dex */
public final class q implements r4.e, r4.d {

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final TreeMap<Integer, q> f24068q = new TreeMap<>();

    /* renamed from: a, reason: collision with root package name */
    public final int f24069a;

    /* renamed from: b, reason: collision with root package name */
    public volatile String f24070b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final long[] f24071c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final double[] f24072d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String[] f24073e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final byte[][] f24074f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final int[] f24075i;

    /* renamed from: p, reason: collision with root package name */
    public int f24076p;

    public q(int i10) {
        this.f24069a = i10;
        int i11 = i10 + 1;
        this.f24075i = new int[i11];
        this.f24071c = new long[i11];
        this.f24072d = new double[i11];
        this.f24073e = new String[i11];
        this.f24074f = new byte[i11];
    }

    @NotNull
    public static final q C(int i10, @NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        TreeMap<Integer, q> treeMap = f24068q;
        synchronized (treeMap) {
            Map.Entry<Integer, q> ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
            if (ceilingEntry != null) {
                treeMap.remove(ceilingEntry.getKey());
                q sqliteQuery = ceilingEntry.getValue();
                sqliteQuery.getClass();
                Intrinsics.checkNotNullParameter(query, "query");
                sqliteQuery.f24070b = query;
                sqliteQuery.f24076p = i10;
                Intrinsics.checkNotNullExpressionValue(sqliteQuery, "sqliteQuery");
                return sqliteQuery;
            }
            Unit unit = Unit.f21786a;
            q qVar = new q(i10);
            Intrinsics.checkNotNullParameter(query, "query");
            qVar.f24070b = query;
            qVar.f24076p = i10;
            return qVar;
        }
    }

    @Override // r4.d
    public final void J(int i10, long j10) {
        this.f24075i[i10] = 2;
        this.f24071c[i10] = j10;
    }

    public final void M() {
        TreeMap<Integer, q> treeMap = f24068q;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f24069a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                Intrinsics.checkNotNullExpressionValue(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i10 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i10;
                }
            }
            Unit unit = Unit.f21786a;
        }
    }

    @Override // r4.d
    public final void V(@NotNull byte[] value, int i10) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f24075i[i10] = 5;
        this.f24074f[i10] = value;
    }

    @Override // r4.e
    public final void a(@NotNull r4.d statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int i10 = this.f24076p;
        if (1 <= i10) {
            int i11 = 1;
            while (true) {
                int i12 = this.f24075i[i11];
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                if (i12 == 5) {
                                    byte[] bArr = this.f24074f[i11];
                                    if (bArr != null) {
                                        statement.V(bArr, i11);
                                    } else {
                                        throw new IllegalArgumentException("Required value was null.".toString());
                                    }
                                }
                            } else {
                                String str = this.f24073e[i11];
                                if (str != null) {
                                    statement.o(i11, str);
                                } else {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                            }
                        } else {
                            statement.c0(this.f24072d[i11], i11);
                        }
                    } else {
                        statement.J(i11, this.f24071c[i11]);
                    }
                } else {
                    statement.f0(i11);
                }
                if (i11 != i10) {
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // r4.d
    public final void c0(double d5, int i10) {
        this.f24075i[i10] = 3;
        this.f24072d[i10] = d5;
    }

    @Override // r4.d
    public final void f0(int i10) {
        this.f24075i[i10] = 1;
    }

    @Override // r4.e
    @NotNull
    public final String h() {
        String str = this.f24070b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // r4.d
    public final void o(int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f24075i[i10] = 4;
        this.f24073e[i10] = value;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
