package og;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import og.a;

/* compiled from: AppStateUpdateHandler.java */
/* loaded from: classes2.dex */
public abstract class b implements a.b {
    private final WeakReference<a.b> appStateCallback;
    private final a appStateMonitor;
    private yg.d currentAppState;
    private boolean isRegisteredForAppState;

    public b() {
        this(a.a());
    }

    public yg.d getAppState() {
        return this.currentAppState;
    }

    public WeakReference<a.b> getAppStateCallback() {
        return this.appStateCallback;
    }

    public void incrementTsnsCount(int i10) {
        this.appStateMonitor.f25833p.addAndGet(i10);
    }

    @Override // og.a.b
    public void onUpdateAppState(yg.d dVar) {
        yg.d dVar2 = this.currentAppState;
        yg.d dVar3 = yg.d.APPLICATION_PROCESS_STATE_UNKNOWN;
        if (dVar2 == dVar3) {
            this.currentAppState = dVar;
        } else if (dVar2 != dVar && dVar != dVar3) {
            this.currentAppState = yg.d.FOREGROUND_BACKGROUND;
        }
    }

    public void registerForAppState() {
        if (this.isRegisteredForAppState) {
            return;
        }
        a aVar = this.appStateMonitor;
        this.currentAppState = aVar.f25839w;
        WeakReference<a.b> weakReference = this.appStateCallback;
        synchronized (aVar.f25831f) {
            aVar.f25831f.add(weakReference);
        }
        this.isRegisteredForAppState = true;
    }

    public void unregisterForAppState() {
        if (!this.isRegisteredForAppState) {
            return;
        }
        a aVar = this.appStateMonitor;
        WeakReference<a.b> weakReference = this.appStateCallback;
        synchronized (aVar.f25831f) {
            aVar.f25831f.remove(weakReference);
        }
        this.isRegisteredForAppState = false;
    }

    public b(@NonNull a aVar) {
        this.isRegisteredForAppState = false;
        this.currentAppState = yg.d.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.appStateMonitor = aVar;
        this.appStateCallback = new WeakReference<>(this);
    }
}
