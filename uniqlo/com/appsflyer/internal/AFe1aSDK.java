package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AFe1aSDK {
    public Executor AFInAppEventParameterName;
    final Timer AFInAppEventType;
    final ExecutorService AFKeystoreWrapper;
    final NavigableSet<AFf1xSDK<?>> AFLogger;

    /* renamed from: d, reason: collision with root package name */
    final NavigableSet<AFf1xSDK<?>> f7723d;

    /* renamed from: e, reason: collision with root package name */
    final List<AFf1xSDK<?>> f7724e;
    final Set<AFf1ySDK> registerClient;
    final Set<AFf1xSDK<?>> unregisterClient;
    final Set<AFf1ySDK> valueOf;
    public final List<AFe1eSDK> values;

    /* renamed from: com.appsflyer.internal.AFe1aSDK$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (AFe1aSDK.this.f7723d) {
                final AFf1xSDK<?> pollFirst = AFe1aSDK.this.f7723d.pollFirst();
                if (pollFirst == null) {
                    return;
                }
                AFe1aSDK.this.unregisterClient.add(pollFirst);
                long valueOf = pollFirst.valueOf();
                AFf1wSDK aFf1wSDK = new AFf1wSDK(Thread.currentThread());
                if (valueOf > 0) {
                    AFe1aSDK.this.AFInAppEventType.schedule(aFf1wSDK, valueOf);
                }
                final AFe1aSDK aFe1aSDK = AFe1aSDK.this;
                aFe1aSDK.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1aSDK.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<AFe1eSDK> it = AFe1aSDK.this.values.iterator();
                        while (it.hasNext()) {
                            it.next().AFKeystoreWrapper(pollFirst);
                        }
                    }
                });
                if (!AFe1aSDK.this.f7723d.isEmpty()) {
                    AFe1aSDK aFe1aSDK2 = AFe1aSDK.this;
                    aFe1aSDK2.AFKeystoreWrapper.submit(new AnonymousClass3());
                }
                try {
                    AFLogger.INSTANCE.d(AFg1bSDK.QUEUE, "starting task execution: ".concat(String.valueOf(pollFirst)));
                    final AFe1fSDK call = pollFirst.call();
                    aFf1wSDK.cancel();
                    final AFe1aSDK aFe1aSDK3 = AFe1aSDK.this;
                    aFe1aSDK3.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1aSDK.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFg1bSDK aFg1bSDK = AFg1bSDK.QUEUE;
                            StringBuilder sb2 = new StringBuilder("execution finished for ");
                            sb2.append(pollFirst);
                            sb2.append(", result: ");
                            sb2.append(call);
                            aFLogger.d(aFg1bSDK, sb2.toString());
                            AFe1aSDK.this.unregisterClient.remove(pollFirst);
                            Iterator<AFe1eSDK> it = AFe1aSDK.this.values.iterator();
                            while (it.hasNext()) {
                                it.next().AFKeystoreWrapper(pollFirst, call);
                            }
                            if (call == AFe1fSDK.SUCCESS) {
                                AFe1aSDK.this.valueOf.add(pollFirst.AFKeystoreWrapper);
                                AFe1aSDK.AFInAppEventParameterName(AFe1aSDK.this);
                                return;
                            }
                            if (pollFirst.values()) {
                                if (AFe1aSDK.AFInAppEventParameterName((AFf1xSDK<?>) pollFirst)) {
                                    synchronized (AFe1aSDK.this.f7723d) {
                                        AFe1aSDK.this.f7724e.add(pollFirst);
                                        for (AFe1eSDK aFe1eSDK : AFe1aSDK.this.values) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1aSDK.this.valueOf.add(pollFirst.AFKeystoreWrapper);
                            AFe1aSDK.AFInAppEventParameterName(AFe1aSDK.this);
                        }
                    });
                } catch (InterruptedIOException | InterruptedException unused) {
                    AFLogger.INSTANCE.d(AFg1bSDK.QUEUE, "task was interrupted: ".concat(String.valueOf(pollFirst)));
                    final AFe1fSDK aFe1fSDK = AFe1fSDK.TIMEOUT;
                    pollFirst.values = aFe1fSDK;
                    final AFe1aSDK aFe1aSDK4 = AFe1aSDK.this;
                    aFe1aSDK4.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1aSDK.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFg1bSDK aFg1bSDK = AFg1bSDK.QUEUE;
                            StringBuilder sb2 = new StringBuilder("execution finished for ");
                            sb2.append(pollFirst);
                            sb2.append(", result: ");
                            sb2.append(aFe1fSDK);
                            aFLogger.d(aFg1bSDK, sb2.toString());
                            AFe1aSDK.this.unregisterClient.remove(pollFirst);
                            Iterator<AFe1eSDK> it = AFe1aSDK.this.values.iterator();
                            while (it.hasNext()) {
                                it.next().AFKeystoreWrapper(pollFirst, aFe1fSDK);
                            }
                            if (aFe1fSDK == AFe1fSDK.SUCCESS) {
                                AFe1aSDK.this.valueOf.add(pollFirst.AFKeystoreWrapper);
                                AFe1aSDK.AFInAppEventParameterName(AFe1aSDK.this);
                                return;
                            }
                            if (pollFirst.values()) {
                                if (AFe1aSDK.AFInAppEventParameterName((AFf1xSDK<?>) pollFirst)) {
                                    synchronized (AFe1aSDK.this.f7723d) {
                                        AFe1aSDK.this.f7724e.add(pollFirst);
                                        for (AFe1eSDK aFe1eSDK : AFe1aSDK.this.values) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1aSDK.this.valueOf.add(pollFirst.AFKeystoreWrapper);
                            AFe1aSDK.AFInAppEventParameterName(AFe1aSDK.this);
                        }
                    });
                } catch (Throwable unused2) {
                    aFf1wSDK.cancel();
                    final AFe1aSDK aFe1aSDK5 = AFe1aSDK.this;
                    final AFe1fSDK aFe1fSDK2 = AFe1fSDK.FAILURE;
                    aFe1aSDK5.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1aSDK.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFg1bSDK aFg1bSDK = AFg1bSDK.QUEUE;
                            StringBuilder sb2 = new StringBuilder("execution finished for ");
                            sb2.append(pollFirst);
                            sb2.append(", result: ");
                            sb2.append(aFe1fSDK2);
                            aFLogger.d(aFg1bSDK, sb2.toString());
                            AFe1aSDK.this.unregisterClient.remove(pollFirst);
                            Iterator<AFe1eSDK> it = AFe1aSDK.this.values.iterator();
                            while (it.hasNext()) {
                                it.next().AFKeystoreWrapper(pollFirst, aFe1fSDK2);
                            }
                            if (aFe1fSDK2 == AFe1fSDK.SUCCESS) {
                                AFe1aSDK.this.valueOf.add(pollFirst.AFKeystoreWrapper);
                                AFe1aSDK.AFInAppEventParameterName(AFe1aSDK.this);
                                return;
                            }
                            if (pollFirst.values()) {
                                if (AFe1aSDK.AFInAppEventParameterName((AFf1xSDK<?>) pollFirst)) {
                                    synchronized (AFe1aSDK.this.f7723d) {
                                        AFe1aSDK.this.f7724e.add(pollFirst);
                                        for (AFe1eSDK aFe1eSDK : AFe1aSDK.this.values) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1aSDK.this.valueOf.add(pollFirst.AFKeystoreWrapper);
                            AFe1aSDK.AFInAppEventParameterName(AFe1aSDK.this);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.appsflyer.internal.AFe1aSDK$4, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements Runnable {
        private /* synthetic */ AFf1xSDK AFInAppEventType;

        public AnonymousClass4(AFf1xSDK aFf1xSDK) {
            this.AFInAppEventType = aFf1xSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean add;
            boolean z10;
            synchronized (AFe1aSDK.this.f7723d) {
                if (AFe1aSDK.this.unregisterClient.contains(this.AFInAppEventType)) {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK = AFg1bSDK.QUEUE;
                    StringBuilder sb2 = new StringBuilder("tried to add already running task: ");
                    sb2.append(this.AFInAppEventType);
                    aFLogger.d(aFg1bSDK, sb2.toString());
                    return;
                }
                if (!AFe1aSDK.this.f7723d.contains(this.AFInAppEventType) && !AFe1aSDK.this.AFLogger.contains(this.AFInAppEventType)) {
                    AFe1aSDK aFe1aSDK = AFe1aSDK.this;
                    AFf1xSDK aFf1xSDK = this.AFInAppEventType;
                    for (AFf1ySDK aFf1ySDK : aFf1xSDK.valueOf) {
                        if (aFe1aSDK.registerClient.contains(aFf1ySDK)) {
                            aFf1xSDK.AFInAppEventParameterName.add(aFf1ySDK);
                        }
                    }
                    if (AFe1aSDK.this.valueOf(this.AFInAppEventType)) {
                        add = AFe1aSDK.this.f7723d.add(this.AFInAppEventType);
                    } else {
                        add = AFe1aSDK.this.AFLogger.add(this.AFInAppEventType);
                        if (add) {
                            AFLogger aFLogger2 = AFLogger.INSTANCE;
                            AFg1bSDK aFg1bSDK2 = AFg1bSDK.QUEUE;
                            StringBuilder sb3 = new StringBuilder("new task was blocked: ");
                            sb3.append(this.AFInAppEventType);
                            aFLogger2.d(aFg1bSDK2, sb3.toString());
                            this.AFInAppEventType.AFKeystoreWrapper();
                        }
                    }
                    if (add) {
                        AFe1aSDK aFe1aSDK2 = AFe1aSDK.this;
                        aFe1aSDK2.f7723d.addAll(aFe1aSDK2.f7724e);
                        AFe1aSDK.this.f7724e.clear();
                    } else {
                        AFLogger aFLogger3 = AFLogger.INSTANCE;
                        AFg1bSDK aFg1bSDK3 = AFg1bSDK.QUEUE;
                        StringBuilder sb4 = new StringBuilder("task not added, it's already in the queue: ");
                        sb4.append(this.AFInAppEventType);
                        aFLogger3.d(aFg1bSDK3, sb4.toString());
                    }
                    if (add) {
                        AFe1aSDK.this.registerClient.add(this.AFInAppEventType.AFKeystoreWrapper);
                        AFLogger aFLogger4 = AFLogger.INSTANCE;
                        AFg1bSDK aFg1bSDK4 = AFg1bSDK.QUEUE;
                        StringBuilder sb5 = new StringBuilder("new task added: ");
                        sb5.append(this.AFInAppEventType);
                        aFLogger4.d(aFg1bSDK4, sb5.toString());
                        for (AFe1eSDK aFe1eSDK : AFe1aSDK.this.values) {
                        }
                        AFe1aSDK aFe1aSDK3 = AFe1aSDK.this;
                        aFe1aSDK3.AFKeystoreWrapper.submit(new AnonymousClass3());
                        AFe1aSDK aFe1aSDK4 = AFe1aSDK.this;
                        synchronized (aFe1aSDK4.f7723d) {
                            for (int size = (aFe1aSDK4.f7723d.size() + aFe1aSDK4.AFLogger.size()) - 40; size > 0; size--) {
                                if (!aFe1aSDK4.AFLogger.isEmpty()) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                boolean isEmpty = true ^ aFe1aSDK4.f7723d.isEmpty();
                                if (isEmpty && z10) {
                                    if (aFe1aSDK4.f7723d.first().compareTo(aFe1aSDK4.AFLogger.first()) > 0) {
                                        aFe1aSDK4.AFInAppEventType(aFe1aSDK4.f7723d);
                                    } else {
                                        aFe1aSDK4.AFInAppEventType(aFe1aSDK4.AFLogger);
                                    }
                                } else if (isEmpty) {
                                    aFe1aSDK4.AFInAppEventType(aFe1aSDK4.f7723d);
                                } else if (z10) {
                                    aFe1aSDK4.AFInAppEventType(aFe1aSDK4.AFLogger);
                                }
                            }
                        }
                        return;
                    }
                    AFLogger aFLogger5 = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK5 = AFg1bSDK.QUEUE;
                    StringBuilder sb6 = new StringBuilder("QUEUE: tried to add already pending task: ");
                    sb6.append(this.AFInAppEventType);
                    aFLogger5.w(aFg1bSDK5, sb6.toString());
                    return;
                }
                AFLogger aFLogger6 = AFLogger.INSTANCE;
                AFg1bSDK aFg1bSDK6 = AFg1bSDK.QUEUE;
                StringBuilder sb7 = new StringBuilder("tried to add already scheduled task: ");
                sb7.append(this.AFInAppEventType);
                aFLogger6.d(aFg1bSDK6, sb7.toString());
            }
        }
    }

    public AFe1aSDK(ExecutorService executorService) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "");
        this.AFInAppEventParameterName = newSingleThreadExecutor;
        this.AFInAppEventType = new Timer(true);
        this.values = new CopyOnWriteArrayList();
        this.valueOf = new CopyOnWriteArraySet();
        this.registerClient = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f7723d = new ConcurrentSkipListSet();
        this.AFLogger = new ConcurrentSkipListSet();
        this.f7724e = new ArrayList();
        this.unregisterClient = Collections.newSetFromMap(new ConcurrentHashMap());
        this.AFKeystoreWrapper = executorService;
    }

    public static boolean AFInAppEventParameterName(AFf1xSDK<?> aFf1xSDK) {
        return ((aFf1xSDK instanceof AFf1dSDK) && aFf1xSDK.AFKeystoreWrapper == AFf1ySDK.ARS_VALIDATE) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean valueOf(AFf1xSDK<?> aFf1xSDK) {
        return this.valueOf.containsAll(aFf1xSDK.AFInAppEventParameterName);
    }

    public final void AFInAppEventType(NavigableSet<AFf1xSDK<?>> navigableSet) {
        AFf1xSDK<?> pollFirst = navigableSet.pollFirst();
        this.valueOf.add(pollFirst.AFKeystoreWrapper);
        Iterator<AFe1eSDK> it = this.values.iterator();
        while (it.hasNext()) {
            it.next().values(pollFirst);
        }
    }

    public static /* synthetic */ void AFInAppEventParameterName(AFe1aSDK aFe1aSDK) {
        synchronized (aFe1aSDK.f7723d) {
            Iterator<AFf1xSDK<?>> it = aFe1aSDK.AFLogger.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                AFf1xSDK<?> next = it.next();
                if (aFe1aSDK.valueOf(next)) {
                    it.remove();
                    aFe1aSDK.f7723d.add(next);
                    z10 = true;
                }
            }
            if (z10) {
                aFe1aSDK.AFKeystoreWrapper.submit(new AnonymousClass3());
            }
        }
    }
}
