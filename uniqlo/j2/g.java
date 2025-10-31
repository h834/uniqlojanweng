package j2;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import d2.y;

/* compiled from: AudioTimestampPoller.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final a f17695a;

    /* renamed from: b, reason: collision with root package name */
    public int f17696b;

    /* renamed from: c, reason: collision with root package name */
    public long f17697c;

    /* renamed from: d, reason: collision with root package name */
    public long f17698d;

    /* renamed from: e, reason: collision with root package name */
    public long f17699e;

    /* renamed from: f, reason: collision with root package name */
    public long f17700f;

    /* compiled from: AudioTimestampPoller.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final AudioTrack f17701a;

        /* renamed from: b, reason: collision with root package name */
        public final AudioTimestamp f17702b = new AudioTimestamp();

        /* renamed from: c, reason: collision with root package name */
        public long f17703c;

        /* renamed from: d, reason: collision with root package name */
        public long f17704d;

        /* renamed from: e, reason: collision with root package name */
        public long f17705e;

        public a(AudioTrack audioTrack) {
            this.f17701a = audioTrack;
        }
    }

    public g(AudioTrack audioTrack) {
        if (y.f11361a >= 19) {
            this.f17695a = new a(audioTrack);
            a();
        } else {
            this.f17695a = null;
            b(3);
        }
    }

    public final void a() {
        if (this.f17695a != null) {
            b(0);
        }
    }

    public final void b(int i10) {
        this.f17696b = i10;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3) {
                    if (i10 == 4) {
                        this.f17698d = 500000L;
                        return;
                    }
                    throw new IllegalStateException();
                }
                this.f17698d = 10000000L;
                return;
            }
            this.f17698d = 10000L;
            return;
        }
        this.f17699e = 0L;
        this.f17700f = -1L;
        this.f17697c = System.nanoTime() / 1000;
        this.f17698d = 10000L;
    }
}
