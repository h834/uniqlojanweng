package nb;

import androidx.annotation.NonNull;
import eb.o;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class c implements ThreadFactory {

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f24341b = new AtomicInteger();

    /* renamed from: c, reason: collision with root package name */
    public final ThreadFactory f24342c = Executors.defaultThreadFactory();

    /* renamed from: a, reason: collision with root package name */
    public final String f24340a = "GAC_Transform";

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread newThread = this.f24342c.newThread(new o(runnable));
        newThread.setName(this.f24340a + "[" + this.f24341b.getAndIncrement() + "]");
        return newThread;
    }
}
