package ce;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: ThreadFactoryBuilder.java */
/* loaded from: classes2.dex */
public final class g implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ThreadFactory f7377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7378b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f7379c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f7380d;

    public g(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool) {
        this.f7377a = threadFactory;
        this.f7378b = str;
        this.f7379c = atomicLong;
        this.f7380d = bool;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f7377a.newThread(runnable);
        Objects.requireNonNull(newThread);
        String str = this.f7378b;
        if (str != null) {
            AtomicLong atomicLong = this.f7379c;
            Objects.requireNonNull(atomicLong);
            newThread.setName(String.format(Locale.ROOT, str, Long.valueOf(atomicLong.getAndIncrement())));
        }
        Boolean bool = this.f7380d;
        if (bool != null) {
            newThread.setDaemon(bool.booleanValue());
        }
        return newThread;
    }
}
