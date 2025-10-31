package xh;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* compiled from: InactivityTimer.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f35738a;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f35742e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f35743f;

    /* renamed from: c, reason: collision with root package name */
    public boolean f35740c = false;

    /* renamed from: b, reason: collision with root package name */
    public final a f35739b = new a();

    /* renamed from: d, reason: collision with root package name */
    public final Handler f35741d = new Handler();

    /* compiled from: InactivityTimer.java */
    /* loaded from: classes2.dex */
    public final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            final boolean z10;
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                if (intent.getIntExtra("plugged", -1) <= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i.this.f35741d.post(new Runnable() { // from class: xh.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        i iVar = i.this;
                        iVar.f35743f = z10;
                        if (iVar.f35740c) {
                            Handler handler = iVar.f35741d;
                            handler.removeCallbacksAndMessages(null);
                            if (iVar.f35743f) {
                                handler.postDelayed(iVar.f35742e, 300000L);
                            }
                        }
                    }
                });
            }
        }
    }

    public i(Context context, n1.g gVar) {
        this.f35738a = context;
        this.f35742e = gVar;
    }

    public final void a() {
        this.f35741d.removeCallbacksAndMessages(null);
        if (this.f35740c) {
            this.f35738a.unregisterReceiver(this.f35739b);
            this.f35740c = false;
        }
    }
}
