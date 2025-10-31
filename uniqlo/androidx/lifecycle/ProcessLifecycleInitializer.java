package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.k;
import androidx.lifecycle.o;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProcessLifecycleInitializer.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements u4.b<r> {
    @Override // u4.b
    @NotNull
    public final List<Class<? extends u4.b<?>>> a() {
        return zr.b0.f39229a;
    }

    @Override // u4.b
    public final r b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        u4.a c10 = u4.a.c(context);
        Intrinsics.checkNotNullExpressionValue(c10, "getInstance(context)");
        if (c10.f32048b.contains(ProcessLifecycleInitializer.class)) {
            AtomicBoolean atomicBoolean = o.f3749a;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!o.f3749a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new o.a());
            }
            a0 a0Var = a0.f3683q;
            Intrinsics.checkNotNullParameter(context, "context");
            a0 a0Var2 = a0.f3683q;
            a0Var2.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            a0Var2.f3688e = new Handler();
            a0Var2.f3689f.f(k.a.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new b0(a0Var2));
            return a0Var2;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
    }
}
