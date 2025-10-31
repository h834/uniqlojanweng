package h2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.p;
import d2.j;
import h2.d0;

/* compiled from: StreamVolumeManager.java */
/* loaded from: classes.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f15346a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f15347b;

    /* renamed from: c, reason: collision with root package name */
    public final a f15348c;

    /* renamed from: d, reason: collision with root package name */
    public final AudioManager f15349d;

    /* renamed from: e, reason: collision with root package name */
    public b f15350e;

    /* renamed from: f, reason: collision with root package name */
    public int f15351f;

    /* renamed from: g, reason: collision with root package name */
    public int f15352g;
    public boolean h;

    /* compiled from: StreamVolumeManager.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    /* compiled from: StreamVolumeManager.java */
    /* loaded from: classes.dex */
    public final class b extends BroadcastReceiver {

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f15353b = 0;

        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            k1 k1Var = k1.this;
            k1Var.f15347b.post(new androidx.activity.e(k1Var, 3));
        }
    }

    public k1(Context context, Handler handler, d0.b bVar) {
        boolean z10;
        Context applicationContext = context.getApplicationContext();
        this.f15346a = applicationContext;
        this.f15347b = handler;
        this.f15348c = bVar;
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
        ac.g.j(audioManager);
        this.f15349d = audioManager;
        this.f15351f = 3;
        this.f15352g = a(audioManager, 3);
        int i10 = this.f15351f;
        if (d2.y.f11361a >= 23) {
            z10 = audioManager.isStreamMute(i10);
        } else if (a(audioManager, i10) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.h = z10;
        b bVar2 = new b();
        try {
            applicationContext.registerReceiver(bVar2, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f15350e = bVar2;
        } catch (RuntimeException e10) {
            d2.k.g("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    public static int a(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            d2.k.g("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    public final void b(int i10) {
        if (this.f15351f == i10) {
            return;
        }
        this.f15351f = i10;
        c();
        d0 d0Var = d0.this;
        androidx.media3.common.f i02 = d0.i0(d0Var.B);
        if (!i02.equals(d0Var.f15193f0)) {
            d0Var.f15193f0 = i02;
            d0Var.f15202l.e(29, new gl.i(i02, 1));
        }
    }

    public final void c() {
        final boolean z10;
        int i10 = this.f15351f;
        AudioManager audioManager = this.f15349d;
        final int a10 = a(audioManager, i10);
        int i11 = this.f15351f;
        if (d2.y.f11361a >= 23) {
            z10 = audioManager.isStreamMute(i11);
        } else if (a(audioManager, i11) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f15352g != a10 || this.h != z10) {
            this.f15352g = a10;
            this.h = z10;
            d0.this.f15202l.e(30, new j.a() { // from class: h2.f0
                @Override // d2.j.a
                public final void invoke(Object obj) {
                    ((p.c) obj).M(a10, z10);
                }
            });
        }
    }
}
