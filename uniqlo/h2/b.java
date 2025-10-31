package h2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import h2.d0;

/* compiled from: AudioBecomingNoisyManager.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f15135a;

    /* renamed from: b, reason: collision with root package name */
    public final a f15136b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15137c;

    /* compiled from: AudioBecomingNoisyManager.java */
    /* loaded from: classes.dex */
    public final class a extends BroadcastReceiver implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final InterfaceC0207b f15138a;

        /* renamed from: b, reason: collision with root package name */
        public final Handler f15139b;

        public a(Handler handler, d0.b bVar) {
            this.f15139b = handler;
            this.f15138a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f15139b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b.this.f15137c) {
                d0.this.y0(-1, 3, false);
            }
        }
    }

    /* compiled from: AudioBecomingNoisyManager.java */
    /* renamed from: h2.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0207b {
    }

    public b(Context context, Handler handler, d0.b bVar) {
        this.f15135a = context.getApplicationContext();
        this.f15136b = new a(handler, bVar);
    }

    public final void a() {
        if (this.f15137c) {
            this.f15135a.unregisterReceiver(this.f15136b);
            this.f15137c = false;
        }
    }
}
