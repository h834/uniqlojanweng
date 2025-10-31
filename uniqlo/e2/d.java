package e2;

import a2.l;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DataSpec.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f12411k = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f12412a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12413b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12414c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f12415d;

    /* renamed from: e, reason: collision with root package name */
    public final Map<String, String> f12416e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12417f;

    /* renamed from: g, reason: collision with root package name */
    public final long f12418g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final int f12419i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f12420j;

    static {
        l.a("media3.datasource");
    }

    public d(Uri uri) {
        this(uri, 0L, -1L);
    }

    public final d a(long j10) {
        long j11 = this.f12418g;
        long j12 = -1;
        if (j11 != -1) {
            j12 = j11 - j10;
        }
        long j13 = j12;
        if (j10 == 0 && j11 == j13) {
            return this;
        }
        return new d(this.f12412a, this.f12413b, this.f12414c, this.f12415d, this.f12416e, this.f12417f + j10, j13, this.h, this.f12419i, this.f12420j);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DataSpec[");
        int i10 = this.f12414c;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    str = "HEAD";
                } else {
                    throw new IllegalStateException();
                }
            } else {
                str = "POST";
            }
        } else {
            str = "GET";
        }
        sb2.append(str);
        sb2.append(" ");
        sb2.append(this.f12412a);
        sb2.append(", ");
        sb2.append(this.f12417f);
        sb2.append(", ");
        sb2.append(this.f12418g);
        sb2.append(", ");
        sb2.append(this.h);
        sb2.append(", ");
        return a0.f.k(sb2, this.f12419i, "]");
    }

    public d(Uri uri, long j10, long j11) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j10, j11, null, 0, null);
    }

    public d(Uri uri, long j10, int i10, byte[] bArr, Map<String, String> map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        boolean z10 = true;
        ac.g.c(j10 + j11 >= 0);
        ac.g.c(j11 >= 0);
        if (j12 <= 0 && j12 != -1) {
            z10 = false;
        }
        ac.g.c(z10);
        this.f12412a = uri;
        this.f12413b = j10;
        this.f12414c = i10;
        this.f12415d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f12416e = Collections.unmodifiableMap(new HashMap(map));
        this.f12417f = j11;
        this.f12418g = j12;
        this.h = str;
        this.f12419i = i11;
        this.f12420j = obj;
    }
}
