package nb;

import androidx.annotation.NonNull;
import eb.o;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final String f24338a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreadFactory f24339b = Executors.defaultThreadFactory();

    public b(@NonNull String str) {
        this.f24338a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread newThread = this.f24339b.newThread(new o(runnable));
        newThread.setName(this.f24338a);
        return newThread;
    }
}
