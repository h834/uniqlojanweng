package h2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import h2.d0;

/* compiled from: AudioFocusManager.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final AudioManager f15174a;

    /* renamed from: b, reason: collision with root package name */
    public final a f15175b;

    /* renamed from: c, reason: collision with root package name */
    public b f15176c;

    /* renamed from: d, reason: collision with root package name */
    public androidx.media3.common.b f15177d;

    /* renamed from: e, reason: collision with root package name */
    public int f15178e;

    /* renamed from: f, reason: collision with root package name */
    public int f15179f;

    /* renamed from: g, reason: collision with root package name */
    public float f15180g = 1.0f;
    public AudioFocusRequest h;

    /* compiled from: AudioFocusManager.java */
    /* loaded from: classes.dex */
    public class a implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f15181a;

        public a(Handler handler) {
            this.f15181a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(final int i10) {
            this.f15181a.post(new Runnable() { // from class: h2.c
                @Override // java.lang.Runnable
                public final void run() {
                    d dVar = d.this;
                    dVar.getClass();
                    boolean z10 = true;
                    int i11 = i10;
                    if (i11 != -3 && i11 != -2) {
                        if (i11 != -1) {
                            if (i11 != 1) {
                                androidx.activity.b.n("Unknown focus change type: ", i11, "AudioFocusManager");
                                return;
                            } else {
                                dVar.d(1);
                                dVar.b(1);
                                return;
                            }
                        }
                        dVar.b(-1);
                        dVar.a();
                        return;
                    }
                    if (i11 != -2) {
                        androidx.media3.common.b bVar = dVar.f15177d;
                        if (bVar == null || bVar.f3907a != 1) {
                            z10 = false;
                        }
                        if (!z10) {
                            dVar.d(3);
                            return;
                        }
                    }
                    dVar.b(0);
                    dVar.d(2);
                }
            });
        }
    }

    /* compiled from: AudioFocusManager.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    public d(Context context, Handler handler, d0.b bVar) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.f15174a = audioManager;
        this.f15176c = bVar;
        this.f15175b = new a(handler);
        this.f15178e = 0;
    }

    public final void a() {
        if (this.f15178e == 0) {
            return;
        }
        int i10 = d2.y.f11361a;
        AudioManager audioManager = this.f15174a;
        if (i10 >= 26) {
            AudioFocusRequest audioFocusRequest = this.h;
            if (audioFocusRequest != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            audioManager.abandonAudioFocus(this.f15175b);
        }
        d(0);
    }

    public final void b(int i10) {
        b bVar = this.f15176c;
        if (bVar != null) {
            d0 d0Var = d0.this;
            boolean j10 = d0Var.j();
            int i11 = 1;
            if (j10 && i10 != 1) {
                i11 = 2;
            }
            d0Var.y0(i10, i11, j10);
        }
    }

    public final void c() {
        if (!d2.y.a(this.f15177d, null)) {
            this.f15177d = null;
            this.f15179f = 0;
        }
    }

    public final void d(int i10) {
        float f10;
        if (this.f15178e == i10) {
            return;
        }
        this.f15178e = i10;
        if (i10 == 3) {
            f10 = 0.2f;
        } else {
            f10 = 1.0f;
        }
        if (this.f15180g == f10) {
            return;
        }
        this.f15180g = f10;
        b bVar = this.f15176c;
        if (bVar != null) {
            d0 d0Var = d0.this;
            d0Var.t0(Float.valueOf(d0Var.f15184a0 * d0Var.A.f15180g), 1, 2);
        }
    }

    public final int e(int i10, boolean z10) {
        boolean z11;
        int requestAudioFocus;
        AudioFocusRequest.Builder builder;
        boolean z12;
        int i11 = 1;
        if (i10 != 1 && this.f15179f == 1) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            a();
            if (z10) {
                return 1;
            }
            return -1;
        }
        if (!z10) {
            return -1;
        }
        if (this.f15178e != 1) {
            int i12 = d2.y.f11361a;
            a aVar = this.f15175b;
            AudioManager audioManager = this.f15174a;
            if (i12 >= 26) {
                AudioFocusRequest audioFocusRequest = this.h;
                if (audioFocusRequest == null) {
                    if (audioFocusRequest == null) {
                        builder = new AudioFocusRequest.Builder(this.f15179f);
                    } else {
                        builder = new AudioFocusRequest.Builder(this.h);
                    }
                    androidx.media3.common.b bVar = this.f15177d;
                    if (bVar != null && bVar.f3907a == 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    bVar.getClass();
                    this.h = builder.setAudioAttributes(bVar.a().f3913a).setWillPauseWhenDucked(z12).setOnAudioFocusChangeListener(aVar).build();
                }
                requestAudioFocus = audioManager.requestAudioFocus(this.h);
            } else {
                androidx.media3.common.b bVar2 = this.f15177d;
                bVar2.getClass();
                requestAudioFocus = audioManager.requestAudioFocus(aVar, d2.y.y(bVar2.f3909c), this.f15179f);
            }
            if (requestAudioFocus == 1) {
                d(1);
            } else {
                d(0);
                i11 = -1;
            }
        }
        return i11;
    }
}
