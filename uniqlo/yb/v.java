package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f37356a;

    /* renamed from: b, reason: collision with root package name */
    public final String f37357b;

    /* renamed from: c, reason: collision with root package name */
    public final long f37358c;

    /* renamed from: d, reason: collision with root package name */
    public final long f37359d;

    /* renamed from: e, reason: collision with root package name */
    public final long f37360e;

    /* renamed from: f, reason: collision with root package name */
    public final long f37361f;

    /* renamed from: g, reason: collision with root package name */
    public final long f37362g;
    public final Long h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f37363i;

    /* renamed from: j, reason: collision with root package name */
    public final Long f37364j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f37365k;

    public v(String str, String str2, long j10) {
        this(str, str2, 0L, 0L, 0L, j10, 0L, null, null, null, null);
    }

    public final v a(long j10, long j11) {
        return new v(this.f37356a, this.f37357b, this.f37358c, this.f37359d, this.f37360e, this.f37361f, j10, Long.valueOf(j11), this.f37363i, this.f37364j, this.f37365k);
    }

    public final v b(Long l10, Long l11, Boolean bool) {
        Boolean bool2;
        if (bool != null && !bool.booleanValue()) {
            bool2 = null;
        } else {
            bool2 = bool;
        }
        return new v(this.f37356a, this.f37357b, this.f37358c, this.f37359d, this.f37360e, this.f37361f, this.f37362g, this.h, l10, l11, bool2);
    }

    public v(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l10, Long l11, Long l12, Boolean bool) {
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.f(str2);
        com.google.android.gms.common.internal.r.b(j10 >= 0);
        com.google.android.gms.common.internal.r.b(j11 >= 0);
        com.google.android.gms.common.internal.r.b(j12 >= 0);
        com.google.android.gms.common.internal.r.b(j14 >= 0);
        this.f37356a = str;
        this.f37357b = str2;
        this.f37358c = j10;
        this.f37359d = j11;
        this.f37360e = j12;
        this.f37361f = j13;
        this.f37362g = j14;
        this.h = l10;
        this.f37363i = l11;
        this.f37364j = l12;
        this.f37365k = bool;
    }
}
