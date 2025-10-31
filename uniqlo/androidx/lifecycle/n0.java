package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServiceLifecycleDispatcher.kt */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final t f3743a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f3744b;

    /* renamed from: c, reason: collision with root package name */
    public a f3745c;

    /* compiled from: ServiceLifecycleDispatcher.kt */
    /* loaded from: classes.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final t f3746a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final k.a f3747b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f3748c;

        public a(@NotNull t registry, @NotNull k.a event) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(event, "event");
            this.f3746a = registry;
            this.f3747b = event;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.f3748c) {
                this.f3746a.f(this.f3747b);
                this.f3748c = true;
            }
        }
    }

    public n0(@NotNull r provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f3743a = new t(provider);
        this.f3744b = new Handler();
    }

    public final void a(k.a aVar) {
        a aVar2 = this.f3745c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f3743a, aVar);
        this.f3745c = aVar3;
        this.f3744b.postAtFrontOfQueue(aVar3);
    }
}
