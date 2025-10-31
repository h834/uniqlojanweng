package g;

import android.content.Intent;
import androidx.activity.k;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityResultContract.kt */
/* loaded from: classes.dex */
public abstract class a<I, O> {

    /* compiled from: ActivityResultContract.kt */
    /* renamed from: g.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0190a<T> {

        /* renamed from: a, reason: collision with root package name */
        public final T f14507a;

        /* JADX WARN: Multi-variable type inference failed */
        public C0190a(Serializable serializable) {
            this.f14507a = serializable;
        }
    }

    @NotNull
    public abstract Intent a(@NotNull k kVar, Object obj);

    public C0190a b(@NotNull k context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract Object c(Intent intent, int i10);
}
