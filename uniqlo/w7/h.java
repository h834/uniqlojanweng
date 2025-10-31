package w7;

import android.app.Application;
import android.content.SharedPreferences;
import io.objectbox.BoxStore;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultLocalFactory.kt */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final jh.h f34079a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final yr.d f34080b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f34081c;

    /* renamed from: d, reason: collision with root package name */
    public final SharedPreferences f34082d;

    public h(@NotNull Application context, @NotNull jh.h gson) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f34079a = gson;
        this.f34080b = yr.e.a(new g(context));
        this.f34081c = yr.e.a(new f(context));
        this.f34082d = context.getSharedPreferences("preferences", 0);
    }

    public final BoxStore a() {
        Object value = this.f34080b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BoxStore) value;
    }
}
