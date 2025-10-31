package androidx.media3.common;

/* loaded from: classes.dex */
public class PlaybackException extends Exception implements d {

    /* renamed from: a, reason: collision with root package name */
    public final int f3870a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3871b;

    static {
        d2.y.G(0);
        d2.y.G(1);
        d2.y.G(2);
        d2.y.G(3);
        d2.y.G(4);
    }

    public PlaybackException(String str, Throwable th2, int i10, long j10) {
        super(str, th2);
        this.f3870a = i10;
        this.f3871b = j10;
    }
}
