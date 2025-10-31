package com.google.firebase.perf.session;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.perf.session.gauges.GaugeManager;
import h2.t0;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import og.a;
import og.b;
import yg.d;

@Keep
/* loaded from: classes2.dex */
public class SessionManager extends b {
    private static final SessionManager instance = new SessionManager();
    private final a appStateMonitor;
    private final Set<WeakReference<vg.b>> clients;
    private final GaugeManager gaugeManager;
    private vg.a perfSession;
    private Future syncInitFuture;

    private SessionManager() {
        this(GaugeManager.getInstance(), vg.a.c(UUID.randomUUID().toString()), a.a());
    }

    public static SessionManager getInstance() {
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setApplicationContext$0(Context context, vg.a aVar) {
        this.gaugeManager.initializeGaugeMetadataManager(context);
        if (aVar.f33431c) {
            this.gaugeManager.logGaugeMetadata(aVar.f33429a, d.FOREGROUND);
        }
    }

    private void logGaugeMetadataIfCollectionEnabled(d dVar) {
        vg.a aVar = this.perfSession;
        if (aVar.f33431c) {
            this.gaugeManager.logGaugeMetadata(aVar.f33429a, dVar);
        }
    }

    private void startOrStopCollectingGauges(d dVar) {
        vg.a aVar = this.perfSession;
        if (aVar.f33431c) {
            this.gaugeManager.startCollectingGauges(aVar, dVar);
        } else {
            this.gaugeManager.stopCollectingGauges();
        }
    }

    public Future getSyncInitFuture() {
        return this.syncInitFuture;
    }

    public void initializeGaugeCollection() {
        d dVar = d.FOREGROUND;
        logGaugeMetadataIfCollectionEnabled(dVar);
        startOrStopCollectingGauges(dVar);
    }

    @Override // og.b, og.a.b
    public void onUpdateAppState(d dVar) {
        super.onUpdateAppState(dVar);
        if (this.appStateMonitor.f25841y) {
            return;
        }
        if (dVar == d.FOREGROUND) {
            updatePerfSession(vg.a.c(UUID.randomUUID().toString()));
        } else if (this.perfSession.d()) {
            updatePerfSession(vg.a.c(UUID.randomUUID().toString()));
        } else {
            startOrStopCollectingGauges(dVar);
        }
    }

    public final vg.a perfSession() {
        return this.perfSession;
    }

    public void registerForSessionUpdates(WeakReference<vg.b> weakReference) {
        synchronized (this.clients) {
            this.clients.add(weakReference);
        }
    }

    public void setApplicationContext(Context context) {
        this.syncInitFuture = Executors.newSingleThreadExecutor().submit(new t0(5, this, context, this.perfSession));
    }

    public void setPerfSession(vg.a aVar) {
        this.perfSession = aVar;
    }

    public void stopGaugeCollectionIfSessionRunningTooLong() {
        if (this.perfSession.d()) {
            this.gaugeManager.stopCollectingGauges();
        }
    }

    public void unregisterForSessionUpdates(WeakReference<vg.b> weakReference) {
        synchronized (this.clients) {
            this.clients.remove(weakReference);
        }
    }

    public void updatePerfSession(vg.a aVar) {
        if (aVar.f33429a == this.perfSession.f33429a) {
            return;
        }
        this.perfSession = aVar;
        synchronized (this.clients) {
            Iterator<WeakReference<vg.b>> it = this.clients.iterator();
            while (it.hasNext()) {
                vg.b bVar = it.next().get();
                if (bVar != null) {
                    bVar.a(aVar);
                } else {
                    it.remove();
                }
            }
        }
        logGaugeMetadataIfCollectionEnabled(this.appStateMonitor.f25839w);
        startOrStopCollectingGauges(this.appStateMonitor.f25839w);
    }

    public SessionManager(GaugeManager gaugeManager, vg.a aVar, a aVar2) {
        this.clients = new HashSet();
        this.gaugeManager = gaugeManager;
        this.perfSession = aVar;
        this.appStateMonitor = aVar2;
        registerForAppState();
    }
}
