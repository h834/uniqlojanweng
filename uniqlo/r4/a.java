package r4;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleSQLiteQuery.kt */
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29004a;

    /* compiled from: SimpleSQLiteQuery.kt */
    /* renamed from: r4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0398a {
        public static void a(@NotNull d statement, Object[] objArr) {
            long j10;
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                if (obj == null) {
                    statement.f0(i10);
                } else if (obj instanceof byte[]) {
                    statement.V((byte[]) obj, i10);
                } else if (obj instanceof Float) {
                    statement.c0(((Number) obj).floatValue(), i10);
                } else if (obj instanceof Double) {
                    statement.c0(((Number) obj).doubleValue(), i10);
                } else if (obj instanceof Long) {
                    statement.J(i10, ((Number) obj).longValue());
                } else if (obj instanceof Integer) {
                    statement.J(i10, ((Number) obj).intValue());
                } else if (obj instanceof Short) {
                    statement.J(i10, ((Number) obj).shortValue());
                } else if (obj instanceof Byte) {
                    statement.J(i10, ((Number) obj).byteValue());
                } else if (obj instanceof String) {
                    statement.o(i10, (String) obj);
                } else if (obj instanceof Boolean) {
                    if (((Boolean) obj).booleanValue()) {
                        j10 = 1;
                    } else {
                        j10 = 0;
                    }
                    statement.J(i10, j10);
                } else {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
            }
        }
    }

    public a(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(query, "query");
        this.f29004a = query;
    }

    @Override // r4.e
    public final void a(@NotNull d statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        C0398a.a(statement, null);
    }

    @Override // r4.e
    @NotNull
    public final String h() {
        return this.f29004a;
    }
}
