package se;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: CustomThreadFactory.java */
/* loaded from: classes2.dex */
public final class a implements ThreadFactory {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f30717e = Executors.defaultThreadFactory();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f30718a = new AtomicLong();

    /* renamed from: b, reason: collision with root package name */
    public final String f30719b;

    /* renamed from: c, reason: collision with root package name */
    public final int f30720c;

    /* renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f30721d;

    public a(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.f30719b = str;
        this.f30720c = i10;
        this.f30721d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = f30717e.newThread(new l0.g(9, this, runnable));
        newThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f30719b, Long.valueOf(this.f30718a.getAndIncrement())));
        return newThread;
    }
}
