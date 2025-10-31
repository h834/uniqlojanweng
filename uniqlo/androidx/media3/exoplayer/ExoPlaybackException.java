package androidx.media3.exoplayer;

import a0.f;
import a2.m;
import ac.g;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.i;
import androidx.media3.exoplayer.source.i;
import com.facebook.stetho.websocket.CloseCodes;
import d2.y;

/* loaded from: classes.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* renamed from: c, reason: collision with root package name */
    public final int f4396c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4397d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4398e;

    /* renamed from: f, reason: collision with root package name */
    public final i f4399f;

    /* renamed from: i, reason: collision with root package name */
    public final int f4400i;

    /* renamed from: p, reason: collision with root package name */
    public final m f4401p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f4402q;

    static {
        y.G(1001);
        y.G(CloseCodes.PROTOCOL_ERROR);
        y.G(1003);
        y.G(1004);
        y.G(1005);
        y.G(CloseCodes.CLOSED_ABNORMALLY);
    }

    public ExoPlaybackException(int i10, int i11, Throwable th2) {
        this(i10, th2, i11, null, -1, null, 4, false);
    }

    public final ExoPlaybackException a(i.b bVar) {
        return new ExoPlaybackException(getMessage(), getCause(), this.f3870a, this.f4396c, this.f4397d, this.f4398e, this.f4399f, this.f4400i, bVar, this.f3871b, this.f4402q);
    }

    public ExoPlaybackException(String str, Throwable th2, int i10, int i11, String str2, int i12, androidx.media3.common.i iVar, int i13, i.b bVar, long j10, boolean z10) {
        super(str, th2, i10, j10);
        g.c(!z10 || i11 == 1);
        g.c(th2 != null || i11 == 3);
        this.f4396c = i11;
        this.f4397d = str2;
        this.f4398e = i12;
        this.f4399f = iVar;
        this.f4400i = i13;
        this.f4401p = bVar;
        this.f4402q = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ExoPlaybackException(int i10, Throwable th2, int i11, String str, int i12, androidx.media3.common.i iVar, int i13, boolean z10) {
        this(TextUtils.isEmpty(null) ? r0 : f.h(r0, ": null"), th2, i11, i10, str, i12, iVar, i13, null, SystemClock.elapsedRealtime(), z10);
        String str2;
        String str3;
        if (i10 == 0) {
            str2 = "Source error";
        } else if (i10 != 1) {
            str2 = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(" error, index=");
            sb2.append(i12);
            sb2.append(", format=");
            sb2.append(iVar);
            sb2.append(", format_supported=");
            int i14 = y.f11361a;
            if (i13 == 0) {
                str3 = "NO";
            } else if (i13 == 1) {
                str3 = "NO_UNSUPPORTED_TYPE";
            } else if (i13 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i13 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i13 != 4) {
                    throw new IllegalStateException();
                }
                str3 = "YES";
            }
            sb2.append(str3);
            str2 = sb2.toString();
        }
    }
}
