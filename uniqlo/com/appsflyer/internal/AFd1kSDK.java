package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AFd1kSDK implements AFd1fSDK {
    private static final int AFInAppEventType = (int) TimeUnit.SECONDS.toMillis(30);
    private ScheduledExecutorService AFInAppEventParameterName;
    private ExecutorService AFKeystoreWrapper;
    private AFe1tSDK AFLogger;
    private AFc1tSDK AFLogger$LogLevel;
    private AFc1fSDK AFPurchaseDetails;
    private AFd1bSDK afDebugLog;
    private AFi1pSDK afErrorLog;
    private AFi1vSDK afErrorLogForExcManagerOnly;
    private AFg1mSDK afInfoLog;
    private AFd1xSDK afLogForce;
    private AFe1bSDK afRDLog;
    private AFg1wSDK afVerboseLog;
    private AFb1tSDK afWarnLog;
    private AFd1oSDK component2;
    private AFg1qSDK component5;

    /* renamed from: d, reason: collision with root package name */
    private AFg1ySDK f7715d;

    /* renamed from: e, reason: collision with root package name */
    private AFh1wSDK f7716e;
    private AFb1aSDK force;
    private AFb1ySDK getCurrency;
    private AFd1uSDK getLevel;
    private AFh1ySDK getPrice;
    private AFi1rSDK getProductId;
    private AFg1uSDK getPurchaseToken;
    private AFc1pSDK getPurchaseType;

    /* renamed from: i, reason: collision with root package name */
    private AFi1cSDK f7717i;
    private AFd1sSDK registerClient;
    private PurchaseHandler unregisterClient;

    /* renamed from: v, reason: collision with root package name */
    private AFj1zSDK f7718v;
    private ExecutorService valueOf;
    public final AFd1nSDK values = new AFd1nSDK();

    /* renamed from: w, reason: collision with root package name */
    private AFe1aSDK f7719w;

    /* loaded from: classes.dex */
    public static class AFa1uSDK implements ThreadFactory {
        private static final AtomicInteger AFInAppEventParameterName = new AtomicInteger();
        private final AtomicInteger AFInAppEventType = new AtomicInteger();

        public AFa1uSDK() {
            AFInAppEventParameterName.incrementAndGet();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            int i10 = AFInAppEventParameterName.get();
            int incrementAndGet = this.AFInAppEventType.incrementAndGet();
            StringBuilder sb2 = new StringBuilder("queue-");
            sb2.append(i10);
            sb2.append("-");
            sb2.append(incrementAndGet);
            return new Thread(runnable, sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    /* renamed from: component1, reason: merged with bridge method [inline-methods] */
    public synchronized AFd1bSDK getPrice() {
        if (this.afDebugLog == null) {
            this.afDebugLog = new AFd1bSDK(this);
        }
        return this.afDebugLog;
    }

    @NonNull
    private synchronized AFg1qSDK component4() {
        if (this.component5 == null) {
            this.component5 = new AFg1qSDK(afInfoLog(), valueOf());
        }
        return this.component5;
    }

    @NonNull
    private synchronized AFe1tSDK getProductId() {
        if (this.AFLogger == null) {
            this.AFLogger = new AFe1tSDK(new AFe1oSDK(AFInAppEventType), AFKeystoreWrapper());
        }
        return this.AFLogger;
    }

    @NonNull
    private synchronized ExecutorService getPurchaseType() {
        if (this.AFKeystoreWrapper == null) {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "");
            this.AFKeystoreWrapper = newSingleThreadExecutor;
        }
        return this.AFKeystoreWrapper;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized ScheduledExecutorService AFInAppEventParameterName() {
        if (this.AFInAppEventParameterName == null) {
            ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(2);
            Intrinsics.checkNotNullExpressionValue(newScheduledThreadPool, "");
            this.AFInAppEventParameterName = newScheduledThreadPool;
        }
        return this.AFInAppEventParameterName;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFd1pSDK AFInAppEventType() {
        Context context = this.values.AFKeystoreWrapper;
        if (context != null) {
            return new AFd1qSDK(AFb1rSDK.values(context));
        }
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized ExecutorService AFKeystoreWrapper() {
        if (this.valueOf == null) {
            this.valueOf = AFd1rSDK.AFInAppEventParameterName();
        }
        return this.valueOf;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFg1mSDK AFLogger() {
        if (this.afInfoLog == null) {
            Context context = this.values.AFKeystoreWrapper;
            if (context != null) {
                if (this.afErrorLog == null) {
                    this.afErrorLog = new AFi1mSDK();
                }
                AFi1pSDK aFi1pSDK = this.afErrorLog;
                if (this.afLogForce == null) {
                    this.afLogForce = new com.appsflyer.internal.AFa1uSDK();
                }
                AFd1xSDK aFd1xSDK = this.afLogForce;
                if (this.f7718v == null) {
                    Context context2 = this.values.AFKeystoreWrapper;
                    if (context2 != null) {
                        this.f7718v = new AFj1vSDK(context2, getPurchaseType());
                    } else {
                        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                    }
                }
                AFj1zSDK aFj1zSDK = this.f7718v;
                if (this.getCurrency == null) {
                    this.getCurrency = new AFa1aSDK();
                }
                AFb1ySDK aFb1ySDK = this.getCurrency;
                AFh1wSDK registerClient = registerClient();
                AFd1pSDK AFInAppEventType2 = AFInAppEventType();
                AFd1sSDK valueOf = valueOf();
                if (this.afErrorLogForExcManagerOnly == null) {
                    Context context3 = this.values.AFKeystoreWrapper;
                    if (context3 != null) {
                        this.afErrorLogForExcManagerOnly = new AFi1vSDK(context3);
                    } else {
                        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                    }
                }
                AFi1vSDK aFi1vSDK = this.afErrorLogForExcManagerOnly;
                AFg1wSDK v4 = v();
                AFb1cSDK aFb1cSDK = new AFb1cSDK();
                AFd1nSDK afInfoLog = afInfoLog();
                AFg1qSDK component4 = component4();
                if (this.component2 == null) {
                    this.component2 = new AFd1oSDK();
                }
                this.afInfoLog = new AFg1iSDK(context, aFi1pSDK, aFd1xSDK, aFj1zSDK, aFb1ySDK, registerClient, AFInAppEventType2, valueOf, aFi1vSDK, v4, aFb1cSDK, afInfoLog, component4, this.component2);
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.afInfoLog;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFh1ySDK AFLogger$LogLevel() {
        if (this.getPrice == null) {
            this.getPrice = new AFh1zSDK(this);
        }
        return this.getPrice;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFi1vSDK AFPurchaseDetails() {
        if (this.afErrorLogForExcManagerOnly == null) {
            Context context = this.values.AFKeystoreWrapper;
            if (context != null) {
                this.afErrorLogForExcManagerOnly = new AFi1vSDK(context);
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.afErrorLogForExcManagerOnly;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFc1tSDK afDebugLog() {
        if (this.AFLogger$LogLevel == null) {
            this.AFLogger$LogLevel = new AFc1tSDK(this);
        }
        return this.AFLogger$LogLevel;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFc1fSDK afErrorLog() {
        if (this.AFPurchaseDetails == null) {
            this.AFPurchaseDetails = new AFc1bSDK(afInfoLog());
        }
        return this.AFPurchaseDetails;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFd1uSDK afErrorLogForExcManagerOnly() {
        if (this.getLevel == null) {
            ExecutorService purchaseType = getPurchaseType();
            ScheduledExecutorService AFInAppEventParameterName = AFInAppEventParameterName();
            AFc1tSDK afDebugLog = afDebugLog();
            if (this.getProductId == null) {
                this.getProductId = new AFi1qSDK();
            }
            this.getLevel = new AFd1ySDK(purchaseType, AFInAppEventParameterName, afDebugLog, this.getProductId);
        }
        return this.getLevel;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFd1nSDK afInfoLog() {
        return this.values;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFi1rSDK afLogForce() {
        if (this.getProductId == null) {
            this.getProductId = new AFi1qSDK();
        }
        return this.getProductId;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFe1bSDK afRDLog() {
        if (this.afRDLog == null) {
            this.afRDLog = new AFe1bSDK(valueOf(), AFInAppEventType());
        }
        return this.afRDLog;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFi1pSDK afVerboseLog() {
        if (this.afErrorLog == null) {
            this.afErrorLog = new AFi1mSDK();
        }
        return this.afErrorLog;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFb1tSDK afWarnLog() {
        if (this.afWarnLog == null) {
            this.afWarnLog = new AFb1iSDK(afInfoLog());
        }
        return this.afWarnLog;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized PurchaseHandler d() {
        if (this.unregisterClient == null) {
            this.unregisterClient = new PurchaseHandler(this);
        }
        return this.unregisterClient;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFg1ySDK e() {
        if (this.f7715d == null) {
            AFg1sSDK aFg1sSDK = new AFg1sSDK(AFInAppEventType());
            this.f7715d = new AFg1ySDK(new AFg1xSDK(), valueOf(), v(), aFg1sSDK, new AFe1rSDK(getProductId(), valueOf(), AppsFlyerProperties.getInstance(), afRDLog()), new AFg1tSDK(valueOf(), aFg1sSDK), w());
        }
        return this.f7715d;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFi1cSDK force() {
        if (this.f7717i == null) {
            this.f7717i = new AFi1cSDK(this);
        }
        return this.f7717i;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFg1uSDK getCurrency() {
        if (this.getPurchaseToken == null) {
            Context context = this.values.AFKeystoreWrapper;
            if (context != null) {
                AFg1rSDK aFg1rSDK = new AFg1rSDK(context, AppsFlyerProperties.getInstance());
                if (this.component2 == null) {
                    this.component2 = new AFd1oSDK();
                }
                this.getPurchaseToken = new AFg1pSDK(aFg1rSDK, this.component2, AppsFlyerProperties.getInstance());
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.getPurchaseToken;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFd1oSDK getLevel() {
        if (this.component2 == null) {
            this.component2 = new AFd1oSDK();
        }
        return this.component2;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFc1pSDK getPurchaseToken() {
        if (this.getPurchaseType == null) {
            this.getPurchaseType = new AFc1eSDK(AFInAppEventType());
        }
        return this.getPurchaseType;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFb1aSDK i() {
        if (this.force == null) {
            this.force = new AFb1gSDK(this);
        }
        return this.force;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFh1wSDK registerClient() {
        if (this.f7716e == null) {
            this.f7716e = new AFh1wSDK(AFInAppEventType());
        }
        return this.f7716e;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFj1zSDK unregisterClient() {
        if (this.f7718v == null) {
            Context context = this.values.AFKeystoreWrapper;
            if (context != null) {
                this.f7718v = new AFj1vSDK(context, getPurchaseType());
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.f7718v;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFg1wSDK v() {
        if (this.afVerboseLog == null) {
            this.afVerboseLog = new AFg1wSDK(afInfoLog(), new AFg1vSDK());
        }
        return this.afVerboseLog;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFd1sSDK valueOf() {
        if (this.registerClient == null) {
            AFd1nSDK afInfoLog = afInfoLog();
            Context context = this.values.AFKeystoreWrapper;
            if (context != null) {
                AFd1qSDK aFd1qSDK = new AFd1qSDK(AFb1rSDK.values(context));
                if (this.component2 == null) {
                    this.component2 = new AFd1oSDK();
                }
                this.registerClient = new AFd1sSDK(afInfoLog, aFd1qSDK, this.component2);
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.registerClient;
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final AFe1rSDK values() {
        return new AFe1rSDK(getProductId(), valueOf(), AppsFlyerProperties.getInstance(), afRDLog());
    }

    @Override // com.appsflyer.internal.AFd1fSDK
    @NonNull
    public final synchronized AFe1aSDK w() {
        if (this.f7719w == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 6, 300L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>() { // from class: com.appsflyer.internal.AFd1kSDK.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
                /* renamed from: valueOf, reason: merged with bridge method [inline-methods] */
                public boolean offer(Runnable runnable) {
                    if (isEmpty()) {
                        return super.offer(runnable);
                    }
                    return false;
                }
            }, new AFa1uSDK());
            threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.appsflyer.internal.d
                @Override // java.util.concurrent.RejectedExecutionHandler
                public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                    AFd1kSDK.values(runnable, threadPoolExecutor2);
                }
            });
            this.f7719w = new AFe1aSDK(threadPoolExecutor);
        }
        return this.f7719w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void values(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException e10) {
            AFLogger.afErrorLogForExcManagerOnly("could not create executor for queue", e10);
            Thread.currentThread().interrupt();
        }
    }
}
