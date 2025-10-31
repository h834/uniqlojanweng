package n5;

import android.content.Context;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: ConstraintTracker.kt */
/* loaded from: classes.dex */
public abstract class f<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final s5.b f24086a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f24087b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f24088c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet<l5.a<T>> f24089d;

    /* renamed from: e, reason: collision with root package name */
    public T f24090e;

    public f(@NotNull Context context, @NotNull s5.b taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.f24086a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f24087b = applicationContext;
        this.f24088c = new Object();
        this.f24089d = new LinkedHashSet<>();
    }

    public abstract T a();

    public final void b(T t7) {
        synchronized (this.f24088c) {
            T t10 = this.f24090e;
            if (t10 != null && Intrinsics.a(t10, t7)) {
                return;
            }
            this.f24090e = t7;
            this.f24086a.b().execute(new m2.a(4, z.M(this.f24089d), this));
            Unit unit = Unit.f21786a;
        }
    }

    public abstract void c();

    public abstract void d();
}
