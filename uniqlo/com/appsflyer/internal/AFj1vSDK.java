package com.appsflyer.internal;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class AFj1vSDK implements AFj1zSDK {
    private static final BitSet AFInAppEventParameterName;
    private final ExecutorService AFInAppEventType;
    private final SensorManager AFKeystoreWrapper;
    private boolean AFLogger;
    private final Runnable afInfoLog;

    /* renamed from: d */
    private final Map<AFj1wSDK, Map<String, Object>> f7823d;

    /* renamed from: e */
    private boolean f7824e;
    private final Map<AFj1wSDK, AFj1wSDK> registerClient;
    private final Runnable unregisterClient;

    /* renamed from: v */
    private final Runnable f7825v;
    private final Handler valueOf;
    private final Object values;

    /* renamed from: com.appsflyer.internal.AFj1vSDK$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (AFj1vSDK.this.values) {
                if (AFj1vSDK.this.f7824e) {
                    AFj1vSDK.this.valueOf.removeCallbacks(AFj1vSDK.this.unregisterClient);
                    AFj1vSDK.this.valueOf.removeCallbacks(AFj1vSDK.this.afInfoLog);
                    AFj1vSDK.this.AFInAppEventType();
                    AFj1vSDK.this.f7824e = false;
                }
            }
        }
    }

    /* renamed from: com.appsflyer.internal.AFj1vSDK$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (AFj1vSDK.this.values) {
                AFj1vSDK.this.valueOf();
                AFj1vSDK.this.valueOf.postDelayed(AFj1vSDK.this.afInfoLog, 150L);
                AFj1vSDK.this.f7824e = true;
            }
        }
    }

    static {
        BitSet bitSet = new BitSet(6);
        AFInAppEventParameterName = bitSet;
        bitSet.set(1);
        bitSet.set(2);
        bitSet.set(4);
    }

    private AFj1vSDK(@NonNull SensorManager sensorManager, Handler handler, ExecutorService executorService) {
        this.values = new Object();
        BitSet bitSet = AFInAppEventParameterName;
        this.registerClient = new HashMap(bitSet.size());
        this.f7823d = new ConcurrentHashMap(bitSet.size());
        this.unregisterClient = new Runnable() { // from class: com.appsflyer.internal.AFj1vSDK.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFj1vSDK.this.values) {
                    AFj1vSDK.this.valueOf();
                    AFj1vSDK.this.valueOf.postDelayed(AFj1vSDK.this.afInfoLog, 150L);
                    AFj1vSDK.this.f7824e = true;
                }
            }
        };
        this.afInfoLog = new f(this, 3);
        this.f7825v = new Runnable() { // from class: com.appsflyer.internal.AFj1vSDK.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (AFj1vSDK.this.values) {
                    if (AFj1vSDK.this.f7824e) {
                        AFj1vSDK.this.valueOf.removeCallbacks(AFj1vSDK.this.unregisterClient);
                        AFj1vSDK.this.valueOf.removeCallbacks(AFj1vSDK.this.afInfoLog);
                        AFj1vSDK.this.AFInAppEventType();
                        AFj1vSDK.this.f7824e = false;
                    }
                }
            }
        };
        this.AFKeystoreWrapper = sensorManager;
        this.valueOf = handler;
        this.AFInAppEventType = executorService;
    }

    @NonNull
    private List<Map<String, Object>> AFLogger() {
        synchronized (this.values) {
            if (!this.registerClient.isEmpty() && this.AFLogger) {
                Iterator<AFj1wSDK> it = this.registerClient.values().iterator();
                while (it.hasNext()) {
                    it.next().AFInAppEventParameterName(this.f7823d, false);
                }
            }
            if (this.f7823d.isEmpty()) {
                return new CopyOnWriteArrayList(Collections.emptyList());
            }
            return new CopyOnWriteArrayList(this.f7823d.values());
        }
    }

    public /* synthetic */ void d() {
        try {
            for (Sensor sensor : this.AFKeystoreWrapper.getSensorList(-1)) {
                if (valueOf(sensor.getType())) {
                    AFj1wSDK aFj1wSDK = new AFj1wSDK(sensor, this.AFInAppEventType);
                    if (!this.registerClient.containsKey(aFj1wSDK)) {
                        this.registerClient.put(aFj1wSDK, aFj1wSDK);
                    }
                    this.AFKeystoreWrapper.registerListener(this.registerClient.get(aFj1wSDK), sensor, 1, this.valueOf);
                }
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("registerListeners error", th2);
        }
        this.AFLogger = true;
    }

    public /* synthetic */ void e() {
        try {
            if (!this.registerClient.isEmpty()) {
                for (AFj1wSDK aFj1wSDK : this.registerClient.values()) {
                    this.AFKeystoreWrapper.unregisterListener(aFj1wSDK);
                    aFj1wSDK.AFInAppEventParameterName(this.f7823d, true);
                }
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("error while unregistering listeners", th2);
        }
        this.AFLogger = false;
    }

    public /* synthetic */ void registerClient() {
        synchronized (this.values) {
            this.valueOf.post(new androidx.activity.n(this, 8));
        }
    }

    @NonNull
    private List<Map<String, Object>> unregisterClient() {
        synchronized (this.values) {
            Iterator<AFj1wSDK> it = this.registerClient.values().iterator();
            while (it.hasNext()) {
                it.next().AFInAppEventParameterName(this.f7823d, true);
            }
            if (this.f7823d.isEmpty()) {
                return new CopyOnWriteArrayList(Collections.emptyList());
            }
            return new CopyOnWriteArrayList(this.f7823d.values());
        }
    }

    private static boolean valueOf(int i10) {
        return i10 >= 0 && AFInAppEventParameterName.get(i10);
    }

    public final void AFInAppEventType() {
        this.valueOf.post(new h(this, 2));
    }

    @Override // com.appsflyer.internal.AFj1zSDK
    public final synchronized void AFKeystoreWrapper() {
        this.valueOf.post(this.f7825v);
    }

    @Override // com.appsflyer.internal.AFj1zSDK
    @NonNull
    public final Map<String, Object> values() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Map<String, Object>> AFLogger = AFLogger();
        if (!AFLogger.isEmpty()) {
            concurrentHashMap.put("sensors", AFLogger);
        } else {
            List<Map<String, Object>> unregisterClient = unregisterClient();
            if (!unregisterClient.isEmpty()) {
                concurrentHashMap.put("sensors", unregisterClient);
            }
        }
        return concurrentHashMap;
    }

    @Override // com.appsflyer.internal.AFj1zSDK
    public final void AFInAppEventParameterName() {
        this.valueOf.post(this.f7825v);
        this.valueOf.post(this.unregisterClient);
    }

    public final void valueOf() {
        this.valueOf.post(new n1.g(this, 12));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AFj1vSDK(@NonNull Context context, ExecutorService executorService) {
        this(r3, new Handler(r0.getLooper()), executorService);
        SensorManager sensorManager = (SensorManager) context.getApplicationContext().getSystemService("sensor");
        HandlerThread handlerThread = new HandlerThread("internal");
        handlerThread.start();
    }
}
