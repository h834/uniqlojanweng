package an;

import android.app.Application;
import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProcessHelper.kt */
/* loaded from: classes2.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final WeakReference<Context> f1579a;

    public l1(@NotNull Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1579a = new WeakReference<>(context);
    }
}
