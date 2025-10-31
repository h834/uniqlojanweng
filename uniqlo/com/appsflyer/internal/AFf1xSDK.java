package com.appsflyer.internal;

import android.net.TrafficStats;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class AFf1xSDK<Result> implements Comparable<AFf1xSDK<?>>, Callable<AFe1fSDK> {

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicInteger f7773e = new AtomicInteger();

    @NonNull
    public final Set<AFf1ySDK> AFInAppEventParameterName;
    public volatile int AFInAppEventType;

    @NonNull
    public final AFf1ySDK AFKeystoreWrapper;
    private Throwable AFLogger;

    /* renamed from: d, reason: collision with root package name */
    private final String f7774d;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7775i;
    private final int registerClient;
    private long unregisterClient;

    @NonNull
    public final Set<AFf1ySDK> valueOf;
    public AFe1fSDK values;

    public AFf1xSDK(@NonNull AFf1ySDK aFf1ySDK, @NonNull AFf1ySDK[] aFf1ySDKArr, String str) {
        HashSet hashSet = new HashSet();
        this.AFInAppEventParameterName = hashSet;
        this.valueOf = new HashSet();
        int incrementAndGet = f7773e.incrementAndGet();
        this.registerClient = incrementAndGet;
        this.f7775i = false;
        this.AFInAppEventType = 0;
        this.AFKeystoreWrapper = aFf1ySDK;
        Collections.addAll(hashSet, aFf1ySDKArr);
        if (str != null) {
            this.f7774d = str;
        } else {
            this.f7774d = String.valueOf(incrementAndGet);
        }
    }

    @NonNull
    public abstract AFe1fSDK AFInAppEventParameterName();

    public void AFKeystoreWrapper(Throwable th2) {
    }

    public final Throwable d() {
        return this.AFLogger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFf1xSDK aFf1xSDK = (AFf1xSDK) obj;
        if (this.AFKeystoreWrapper != aFf1xSDK.AFKeystoreWrapper) {
            return false;
        }
        return this.f7774d.equals(aFf1xSDK.f7774d);
    }

    public final int hashCode() {
        return this.f7774d.hashCode() + (this.AFKeystoreWrapper.hashCode() * 31);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: registerClient, reason: merged with bridge method [inline-methods] */
    public final AFe1fSDK call() {
        TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
        this.values = null;
        this.AFLogger = null;
        long currentTimeMillis = System.currentTimeMillis();
        this.AFInAppEventType++;
        try {
            AFe1fSDK AFInAppEventParameterName = AFInAppEventParameterName();
            this.values = AFInAppEventParameterName;
            return AFInAppEventParameterName;
        } finally {
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.AFKeystoreWrapper);
        sb2.append("-");
        sb2.append(this.f7774d);
        String obj = sb2.toString();
        if (!String.valueOf(this.registerClient).equals(this.f7774d)) {
            StringBuilder m4 = a2.p.m(obj, "-");
            m4.append(this.registerClient);
            return m4.toString();
        }
        return obj;
    }

    public final boolean unregisterClient() {
        return this.f7775i;
    }

    public abstract long valueOf();

    public abstract boolean values();

    public void AFKeystoreWrapper() {
        this.f7775i = true;
    }

    @Override // java.lang.Comparable
    /* renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AFf1xSDK<?> aFf1xSDK) {
        int i10 = this.AFKeystoreWrapper.AFPurchaseDetails - aFf1xSDK.AFKeystoreWrapper.AFPurchaseDetails;
        if (i10 != 0) {
            return i10;
        }
        if (this.f7774d.equals(aFf1xSDK.f7774d)) {
            return 0;
        }
        return this.registerClient - aFf1xSDK.registerClient;
    }

    public void AFInAppEventType() {
    }
}
