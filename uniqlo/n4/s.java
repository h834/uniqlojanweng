package n4;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedSQLiteStatement.kt */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f24079a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f24080b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f24081c;

    /* compiled from: SharedSQLiteStatement.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<r4.f> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final r4.f invoke() {
            return s.this.b();
        }
    }

    public s(@NotNull o database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f24079a = database;
        this.f24080b = new AtomicBoolean(false);
        this.f24081c = yr.e.a(new a());
    }

    @NotNull
    public final r4.f a() {
        this.f24079a.a();
        if (this.f24080b.compareAndSet(false, true)) {
            return (r4.f) this.f24081c.getValue();
        }
        return b();
    }

    public final r4.f b() {
        String sql = c();
        o oVar = this.f24079a;
        oVar.getClass();
        Intrinsics.checkNotNullParameter(sql, "sql");
        oVar.a();
        oVar.b();
        return oVar.g().S().s(sql);
    }

    @NotNull
    public abstract String c();

    public final void d(@NotNull r4.f statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        if (statement == ((r4.f) this.f24081c.getValue())) {
            this.f24080b.set(false);
        }
    }
}
